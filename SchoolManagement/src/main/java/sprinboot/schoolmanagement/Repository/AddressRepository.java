package sprinboot.schoolmanagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sprinboot.schoolmanagement.Model.Address;

public interface AddressRepository extends JpaRepository<Address,Integer> {
    Address findAddressById(Integer id);
}
