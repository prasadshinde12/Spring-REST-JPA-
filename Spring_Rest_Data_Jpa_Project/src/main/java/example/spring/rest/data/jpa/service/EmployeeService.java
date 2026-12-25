package example.spring.rest.data.jpa.service;

import example.spring.rest.data.jpa.model.Department;
import example.spring.rest.data.jpa.model.Employee;
import example.spring.rest.data.jpa.repo.DepartmentRepository;
import example.spring.rest.data.jpa.repo.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository empRepo;

    @Autowired
    private DepartmentRepository deptRepo;

    public  void create(Employee emp){
        empRepo.save(emp);
    }
    public Employee retrieveOne(Integer empNo) {

        return empRepo.findById(empNo).orElse(null);
    }

    public void linkEmpToDept(Integer empNo,Integer deptNo){

        Employee foundEmp = empRepo.findById(empNo).orElse(null);
        Department foundDept = deptRepo.findById(deptNo).orElse(null);
        if(foundEmp != null && foundDept != null ){
            foundDept.addEmployee(foundEmp);
            deptRepo.save(foundDept);
        }
    }
    }
