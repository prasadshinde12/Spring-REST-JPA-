package example.spring.rest.data.jpa.repo;

import example.spring.rest.data.jpa.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee , Integer > {
}
