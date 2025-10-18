package com.example.models.data;

import java.util.List;
import java.util.Optional;

import com.example.models.domains.Employee;

public interface DataAccessible {
  Optional<Employee> findById(int id);
  List<Employee> findAll();
  void store(Employee employee);
  void delete(int id);
  void update(int id, Employee employee);
}
