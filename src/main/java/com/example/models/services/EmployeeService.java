package com.example.models.services;

import java.util.List;

import com.example.models.data.DataAccessible;
import com.example.models.domains.Employee;

public class EmployeeService {
  private final DataAccessible<Employee> dataAccessible;

  public EmployeeService(DataAccessible<Employee> dataAccessible) {
    this.dataAccessible = dataAccessible;
  }

  public boolean createEmployee(Employee employee) {
    dataAccessible.store(employee);
    return true;
  }

  public List<Employee> findAll() {
    return dataAccessible.findAll();
  }
}
