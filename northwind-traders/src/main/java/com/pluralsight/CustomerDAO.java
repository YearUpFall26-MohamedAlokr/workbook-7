package com.pluralsight;

import com.pluralsight.models.Customer;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public List<Customer> getCustomers() throws SQLException {

        String sql = """
                SELECT ContactName,
                       CompanyName,
                       City,
                       Country,
                       Phone
                FROM customers
                ORDER BY Country;
                """;

        BasicDataSource dataSource = new BasicDataSource();

        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup26");

        List<Customer> customers = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                String contactName = resultSet.getString("ContactName");
                String companyName = resultSet.getString("CompanyName");
                String city = resultSet.getString("City");
                String country = resultSet.getString("Country");
                String phone = resultSet.getString("Phone");

                Customer customer = new Customer(
                        contactName,
                        companyName,
                        city,
                        country,
                        phone
                );

                customers.add(customer);
            }
        } finally {
            dataSource.close();
        }

        return customers;
    }
}
