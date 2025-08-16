package sprinboot.schoolmanagement.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.schoolmanagement.API.ApiException;
import sprinboot.schoolmanagement.DTO.AddressDTO;
import sprinboot.schoolmanagement.Model.Address;
import sprinboot.schoolmanagement.Model.Teacher;
import sprinboot.schoolmanagement.Repository.AddressRepository;
import sprinboot.schoolmanagement.Repository.TeacherRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public void addAddress(AddressDTO addressDTO) {
        Teacher teacher = teacherRepository.findTeacherById(addressDTO.getTeacher_Id());
        if (teacher == null) {
            throw new ApiException("cannot find teacher with id " + addressDTO.getTeacher_Id());
        }
        Address address = new Address(null, addressDTO.getArea(), addressDTO.getStreet(), addressDTO.getBuildingNumber(), teacher);
        addressRepository.save(address);
    }

    public void updateAddress(AddressDTO addressDTO) {
        Address address = addressRepository.findAddressById(addressDTO.getTeacher_Id());
        if (address == null) {
            throw new ApiException("cannot find address with id " + addressDTO.getTeacher_Id());
        }

        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());
        addressRepository.save(address);
    }

    public void deleteAddress(Integer teacherId) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if (teacher == null) {
            throw new ApiException("cannot find teacher with id " + teacherId);
        }

        Address address = teacher.getAddress();
        if (address == null) throw new ApiException("Selected teacher does not have address");

        teacher.setAddress(null);
        teacherRepository.save(teacher);
        addressRepository.delete(address);
    }
}
