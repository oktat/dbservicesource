package com.example.models.data;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.example.models.database.DatabaseAccessible;
import com.example.models.domains.Employee;

public class EmployeeSource implements DataAccessible<Employee> {
  Connection conn = null;
  public EmployeeSource(DatabaseAccessible databaseAccessible) {
    conn = databaseAccessible.connect().get();
  }
  @Override
  public void store(Employee employee) {
    try {
      tryStore(employee);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void tryStore(Employee employee) throws SQLException {
    String sql = "INSERT INTO employees (name, city, salary) VALUES (?, ?, ?)";
    PreparedStatement stmt = conn.prepareStatement(sql);
    stmt.setString(1, employee.getName());
    stmt.setString(2, employee.getCity());
    stmt.setBigDecimal(3, employee.getSalary());
    stmt.execute();
  }

  @Override
  public Optional<Employee> findById(int id) {
    String sql = "SELECT * FROM employees WHERE id = ?";
    try {
      PreparedStatement stmt = conn.prepareStatement(sql);
      stmt.setInt(1, id);
      ResultSet rs = stmt.executeQuery();

      while (rs.next()) {
        String name = rs.getString("name");
        String city = rs.getString("city");
        BigDecimal salary = rs.getBigDecimal("salary");
        Employee employee = new Employee(name, city, salary);
        employee.setId(id);
        return Optional.of(employee);
      }
      return Optional.empty();
    } catch (SQLException e) {
      e.printStackTrace();
      return Optional.empty();
    }

  }

  @Override
  public List<Employee> findAll() {
    String sql = "SELECT * FROM employees";
    try {
      PreparedStatement stmt = conn.prepareStatement(sql);
      ResultSet rs = stmt.executeQuery();
      List<Employee> employees = new java.util.ArrayList<>();

      while (rs.next()) {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String city = rs.getString("city");
        BigDecimal salary = rs.getBigDecimal("salary");
        Employee employee = new Employee(name, city, salary);
        employee.setId(id);
        employees.add(employee);
      }

      return employees;
    } catch (SQLException e) {
      e.printStackTrace();
      return null;
    }
  }

  @Override
  public void delete(int id) {
    String sql = "DELETE FROM employees WHERE id = ?";
    try {
      PreparedStatement stmt = conn.prepareStatement(sql);
      stmt.setInt(1, id);
      stmt.execute();
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  @Override
  public void update(int id, Employee employee) {

    String sql = "UPDATE employees SET name = ?, city = ?, salary = ? WHERE id = ?";
    try {
      PreparedStatement stmt = conn.prepareStatement(sql);
      stmt.setString(1, employee.getName());
      stmt.setString(2, employee.getCity());
      stmt.setBigDecimal(3, employee.getSalary());
      stmt.setInt(4, id);
      stmt.execute();
    } catch (SQLException e) {
      e.printStackTrace();
    }

  }
}
