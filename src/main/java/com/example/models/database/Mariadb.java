package com.example.models.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Optional;

public class Mariadb implements DatabaseAccessible {

  @Override
  public Optional<Connection>  connect() {
    try {
      return tryConnect();
    } catch (ClassNotFoundException e) {
      System.err.println(e.getMessage());
      return Optional.empty();
    } catch (SQLException e) {
      System.err.println(e.getMessage());
      return Optional.empty();
    }
  }

  private Optional<Connection> tryConnect() 
  throws SQLException, ClassNotFoundException {
    Class.forName("org.mariadb.jdbc.Driver");
    String url = "jdbc:mariadb://localhost:3306/emps";
    String user = "emps";
    String password = "titok";
    Connection conn = DriverManager.getConnection(url, user, password);
    return Optional.of(conn);
  }
  
}
