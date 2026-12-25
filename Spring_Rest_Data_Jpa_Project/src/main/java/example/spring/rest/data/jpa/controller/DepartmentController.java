package example.spring.rest.data.jpa.controller;

import example.spring.rest.data.jpa.model.Department;
import example.spring.rest.data.jpa.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/departments")

public class DepartmentController {

    @Autowired
    private DepartmentService deptService;
@PostMapping
public void create(@RequestBody Department dept){


}
@GetMapping
    public Department retrieveOne(@PathVariable Integer deptId){
    return deptService.retreiveOne(deptId);

}

}
