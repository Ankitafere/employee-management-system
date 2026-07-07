package com.ankita.ems.service;

import com.ankita.ems.exception.EmployeeNotFoundException;
import com.ankita.ems.model.Employee;
import com.ankita.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add Employee
    public void addEmployee(Employee employee) throws SQLException {
        repository.addEmployee(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() throws SQLException {
        return repository.getAllEmployees();
    }

    // Get Employee By Id
    public Employee getEmployeeById(int id) throws SQLException {

        Employee employee = repository.getEmployeeById(id);

        if (employee == null) {
            throw new EmployeeNotFoundException("Employee not found with id : " + id);
        }

        return employee;
    }

    // Update Employee
    public void updateEmployee(int id, Employee employee) throws SQLException {

        Employee existingEmployee = repository.getEmployeeById(id);

        if (existingEmployee == null) {
            throw new EmployeeNotFoundException("Employee not found with id : " + id);
        }

        repository.updateEmployee(id, employee);
    }

    // Delete Employee
    public void deleteEmployee(int id) throws SQLException {

        Employee existingEmployee = repository.getEmployeeById(id);

        if (existingEmployee == null) {
            throw new EmployeeNotFoundException("Employee not found with id : " + id);
        }

        repository.deleteEmployee(id);
    }
}