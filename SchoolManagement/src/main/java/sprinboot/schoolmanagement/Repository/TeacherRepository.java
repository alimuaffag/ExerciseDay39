package sprinboot.schoolmanagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sprinboot.schoolmanagement.Model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
    Teacher findTeacherById(Integer id);
}
