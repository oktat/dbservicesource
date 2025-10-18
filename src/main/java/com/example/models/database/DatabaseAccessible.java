package com.example.models.database;

import java.sql.Connection;
import java.util.Optional;

public interface DatabaseAccessible {
  public Optional<Connection> connect();
}
