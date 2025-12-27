package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee createEmployee(Employee e)
    {
        return repo.save(e);
    }

    public Employee getEmployeeById(Long id)
    {
        Optional<Employee> e = repo.findById(id);
        if(e.isPresent())
        {
            return e.get();
        }
        else
        {
            throw new RuntimeException("there is no id found");
        }
    }

    public List<Employee> getAllEmployee()
    {
        List<Employee> e = repo.findAll();
        if(e.isEmpty())
        {
            throw new RuntimeException("there is no details");
        }
        else{
            return e;
        }
    }

    public Employee updateEmployee(Long id,Employee ue)
    {
        Employee ee = repo.findById(id).orElseThrow(()->new RuntimeException("no id"));
        ee.setName(ue.getName());
        ee.setEmpCode(ue.getEmpCode());
        ee.setDepartment(ue.getDepartment());
        ee.setEmail(ue.getEmail());
        return repo.save(ee);
    }
}
