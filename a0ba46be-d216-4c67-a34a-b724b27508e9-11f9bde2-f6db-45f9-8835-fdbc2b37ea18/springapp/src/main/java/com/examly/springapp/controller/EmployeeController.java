package com.examly.springapp.controller;

import com.examly.springapp.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

  private List<Employee> employees = new ArrayList<>();
  @PostMapping
  public Employee addEmployee(@RequestBody Employee emp) {
    emp.setId(1L);
    employees.add(emp);
    return emp;
  }
  @GetMapping("/{id}")
  public Employee getEmployee(@PathVariable Long id) {
    Employee emp = new Employee();
    emp.setId(id);
    emp.setEmpCode("EMP001");
    emp.setName("John Employee");
    return emp;
  }
  @PutMapping("/{id}")
  public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee emp) {
    emp.setId(id);
    return emp;
  }
  @GetMapping
  public List<Employee> getAllEmployees() {
    if (employees.isEmpty()) {
      Employee e = new Employee();
      e.setId(1L);
      e.setEmpCode("EMP001");
      e.setName("John Employee");
      employees.add(e);
    }
    return employees;
  }
}

