package com.pluralsight;

import com.pluralsight.models.product;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class productDOA {

    public List<product> getProducts() throws SQLException {

        String sqlAllProducts = """
                SELECT ProductID,
                       ProductName,
                       SupplierID,
                       CategoryID,
                       QuantityPerUnit,
                       UnitPrice,
                       UnitsInStock,
                       UnitsOnOrder,
                       ReorderLevel,
                       Discontinued
                FROM products;
                """;

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

        List<product> products = new ArrayList<>();

        try (Connection connection = basicDataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlAllProducts);
             ResultSet resultset = statement.executeQuery()) {

            while (resultset.next()) {

                int ProductID = resultset.getInt("ProductID");
                String ProductName = resultset.getString("ProductName");
                int SupplierID = resultset.getInt("SupplierID");
                int CategoryID = resultset.getInt("CategoryID");
                String QuantityPerUnit = resultset.getString("QuantityPerUnit");
                double UnitPrice = resultset.getDouble("UnitPrice");
                int UnitsInStock = resultset.getInt("UnitsInStock");
                int UnitsOnOrder = resultset.getInt("UnitsOnOrder");
                int ReorderLevel = resultset.getInt("ReorderLevel");
                boolean Discontinued = resultset.getBoolean("Discontinued");

                product product = new product(
                        ProductID,
                        ProductName,
                        SupplierID,
                        CategoryID,
                        QuantityPerUnit,
                        UnitPrice,
                        UnitsInStock,
                        UnitsOnOrder,
                        Discontinued,
                        ReorderLevel
                );

                products.add(product);
            }
        }

        return products;
    }
}