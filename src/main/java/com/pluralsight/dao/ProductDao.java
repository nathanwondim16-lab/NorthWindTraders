package com.pluralsight.dao;

import com.pluralsight.database.DataSourceManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDao {

    public void displayAllProducts() {
        String sql = """
                SELECT ProductID, ProductName, UnitPrice
                FROM Products;
                """;

        try (Connection conn = DataSourceManager.getDataSource().getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery();
        ) {

            while(resultSet.next()) {
                System.out.printf("""
                        "ID: %d | Name: %s | Price: %.2f%n%s
                        """,
                        resultSet.getInt("ProductID"),
                        resultSet.getString("ProductName"),
                        resultSet.getDouble("UnitPrice"),
                        "-".repeat(70)
                );
            }

            System.out.println("\n");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
