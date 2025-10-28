package com.example;

// import java.math.BigDecimal;
import java.util.List;

import com.example.models.data.DataAccessible;
import com.example.models.data.EmployeeSource;
import com.example.models.database.Sqlite;
import com.example.models.domains.Employee;

public class Main {
    public static void main(String[] args) {
        System.out.println("Adatbázis...");
        DataAccessible<Employee> employeeSource = new EmployeeSource(new Sqlite());
        // Employee employee = new Employee("Szilvia", "Szeged", new BigDecimal("250000"));
        // employeeSource.store(employee);
        List<Employee> employees = employeeSource.findAll();
        for (Employee emp : employees) {
            System.out.printf("%d: %s\n", emp.getId(), emp.getName());
        }
    }
}
