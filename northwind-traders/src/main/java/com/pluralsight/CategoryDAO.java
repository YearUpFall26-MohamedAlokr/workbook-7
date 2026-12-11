package com.pluralsight;

import com.pluralsight.models.Category;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    public List<Category> getCategories() throws SQLException {

        String sql = """
                SELECT CategoryID, CategoryName
                FROM categories
                ORDER BY CategoryID;
                """;

        List<Category> categories = new ArrayList<>();

        BasicDataSource dataSource = new BasicDataSource();

        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup26");

        try (BasicDataSource ds = dataSource;
             Connection connection = ds.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                int categoryID = resultSet.getInt("CategoryID");
                String categoryName = resultSet.getString("CategoryName");

                Category category = new Category(categoryID, categoryName);

                categories.add(category);
            }
        }

        return categories;
    }
}