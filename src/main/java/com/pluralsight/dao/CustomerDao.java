package com.pluralsight.dao;

import com.pluralsight.database.DataSourceManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDao {

    public void displayAllCustomers() {
        String sql = """
                SELECT CustomerID, ContactName, ContactTitle, City
                FROM Customers;
                """;

        try (Connection conn = DataSourceManager.getDataSource().getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()
        ) {
            while(resultSet.next()) {
                System.out.printf("""
                        "ID: %s | Name: %s | Job Title: %s | City: %s%n%s
                        """,
                        resultSet.getString("CustomerID"),
                        resultSet.getString("ContactName"),
                        resultSet.getString("ContactTitle"),
                        resultSet.getString("City"),
                        "-".repeat(70)
                );
            }

            System.out.println("\n");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
