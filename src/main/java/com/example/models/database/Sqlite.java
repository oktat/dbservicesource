package com.example.models.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Optional;

public class Sqlite implements DatabaseAccessible {
  public Optional<Connection> connect() {
    try {
      return tryConnect();
    } catch (ClassNotFoundException e) {
      System.err.println(e.getMessage());
      return null;
    } catch (SQLException e) {
      System.err.println(e.getMessage());
      return null;
    }
  }
  private Optional<Connection> tryConnect()
  throws ClassNotFoundException, SQLException {
    Class.forName("org.sqlite.JDBC");
    String url = "jdbc:sqlite:database.sqlite";
    return Optional.of(DriverManager.getConnection(url));
  }
}
