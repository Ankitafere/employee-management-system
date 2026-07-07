package com.ankita.ems.repository;

import com.ankita.ems.model.Employee;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {

    private final Connection connection;

    public EmployeeRepository(Connection connection) {
        this.connection = connection;
    }

    public void addEmployee(Employee employee) throws SQLException {

        String sql = "INSERT INTO employee(name, department, salary) VALUES (?, ?, ?)";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, employee.getName());
        ps.setString(2, employee.getDepartment());
        ps.setDouble(3, employee.getSalary());

        ps.executeUpdate();
        ps.close();

    }
    public List<Employee> getAllEmployees() throws SQLException {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employee";

        PreparedStatement ps = connection.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Employee employee = new Employee();

            employee.setId(rs.getInt("id"));
            employee.setName(rs.getString("name"));
            employee.setDepartment(rs.getString("department"));
            employee.setSalary(rs.getDouble("salary"));

            employees.add(employee);

        }
        rs.close();
        ps.close();

        return employees;
    }
    public Employee getEmployeeById(int id) throws SQLException {

        String sql = "SELECT * FROM employee WHERE id=?";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        Employee employee = null;

        if (rs.next()) {

            employee = new Employee();

            employee.setId(rs.getInt("id"));
            employee.setName(rs.getString("name"));
            employee.setDepartment(rs.getString("department"));
            employee.setSalary(rs.getDouble("salary"));
        }

        rs.close();
        ps.close();

        return employee;
    }

    public void updateEmployee(int id, Employee employee) throws SQLException {

        String sql = "UPDATE employee SET name=?, department=?, salary=? WHERE id=?";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, employee.getName());
        ps.setString(2, employee.getDepartment());
        ps.setDouble(3, employee.getSalary());
        ps.setInt(4, id);

        ps.executeUpdate();
        ps.close();
    }

    public void deleteEmployee(int id) throws SQLException {

        String sql = "DELETE FROM employee WHERE id=?";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();
        ps.close();
    }
}