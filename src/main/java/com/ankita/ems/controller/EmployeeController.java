package com.ankita.ems.controller;
import java.util.List;
import com.ankita.ems.model.Employee;
import com.ankita.ems.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAllEmployees() throws SQLException {
        return service.getAllEmployees();
    }

    @PostMapping
    public String addEmployee(@RequestBody Employee employee) throws SQLException {
        service.addEmployee(employee);
        return "Employee Added Successfully";
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) throws SQLException {
        return service.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id,
                                 @RequestBody Employee employee) throws SQLException {

        service.updateEmployee(id, employee);

        return "Employee Updated Successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) throws SQLException {

        service.deleteEmployee(id);

        return "Employee Deleted Successfully";
    }
}