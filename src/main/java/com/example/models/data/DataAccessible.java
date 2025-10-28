package com.example.models.data;

import java.util.List;
import java.util.Optional;

public interface DataAccessible<T> {
  Optional<T> findById(int id);
  List<T> findAll();
  void store(T employee);
  void delete(int id);
  void update(int id, T employee);
}
