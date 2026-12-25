package example.spring.rest.data.jpa.repo;

import example.spring.rest.data.jpa.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Integer> {


}
