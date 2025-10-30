package com.dailycodebuffer.department_service.controller;

import com.dailycodebuffer.department_service.model.Department;
import com.dailycodebuffer.department_service.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentRepository departmentRepos;

    private static final Logger LOGGER
            = LoggerFactory.getLogger(DepartmentController.class);

    @PostMapping("")
    public Department add(@RequestBody Department department){
        LOGGER.info("Department add: {}", department);
        return departmentRepos.addDepartment(department);
    }

    @GetMapping("")
    public List<Department> findAll(){
        LOGGER.info("Department find");
        return departmentRepos.findAll();
    }

    @GetMapping("/{id}")
    public Department findById(@PathVariable Long id){
        LOGGER.info("Department find: id={}", id);
        return departmentRepos.findById(id);
    }
}
