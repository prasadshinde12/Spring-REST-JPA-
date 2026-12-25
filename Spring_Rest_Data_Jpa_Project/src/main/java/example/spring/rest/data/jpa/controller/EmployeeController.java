package example.spring.rest.data.jpa.controller;

import example.spring.rest.data.jpa.model.Employee;
import example.spring.rest.data.jpa.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService empService;

    @PostMapping
    public void create(@RequestBody Employee emp){
        empService.create(emp);
    }

    @GetMapping("/{empId}")

    public Employee retrieveOne(@PathVariable Integer empId){
        return empService.retrieveOne(empId);
    }

    @PutMapping("/link/{empId}/with-dept/{deptid}")
    public void linkEmpWithDept(@PathVariable Integer empId,
                                @PathVariable Integer deptId)
    {
empService.linkEmpToDept(empId,deptId);
    }

}
