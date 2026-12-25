package example.spring.rest.data.jpa.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.spring.rest.data.jpa.model.Department;
import example.spring.rest.data.jpa.repo.DepartmentRepository;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository deptRepo;

    public void create(Department dept)
    {
        deptRepo.save(dept);
    }

    public Collection<Department> retreiveAll()
    {
        return deptRepo.findAll();
    }

    public Department retreiveOne(Integer deptId)
    {
        return deptRepo.findById(deptId).orElse(null);
    }
}