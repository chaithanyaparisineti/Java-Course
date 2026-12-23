
package com.customer.dao;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.customer.model.Customer;

@Repository
public class CustomerDAO {

    private final JdbcTemplate jdbcTemplate;

    public CustomerDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // CREATE
    public int saveCustomer(Customer customer) {

        String sql = "INSERT INTO customers "
                + "(name, email, phone, address) "
                + "VALUES (?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement ps =
                    connection.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getAddress());

            return ps;

        }, keyHolder);

        Number key = keyHolder.getKey();

        if (key == null) {
            throw new IllegalStateException(
                "Customer ID was not generated");
        }

        return key.intValue();
    }

    // READ ALL
    public List<Customer> getAllCustomers() {

        String sql =
                "SELECT * FROM customers ORDER BY id DESC";

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Customer.class));
    }

    // READ BY ID
    public Customer getCustomerById(int id) {

        String sql =
                "SELECT * FROM customers WHERE id = ?";

        List<Customer> customers = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Customer.class),
                id);

        if (customers.isEmpty()) {
            return null;
        }

        return customers.get(0);
    }

    // UPDATE
    public int updateCustomer(Customer customer) {

        String sql = "UPDATE customers SET "
                + "name = ?, email = ?, phone = ?, address = ? "
                + "WHERE id = ?";

        return jdbcTemplate.update(
                sql,
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress(),
                customer.getId());
    }

    // DELETE
    public int deleteCustomer(int id) {

        String sql =
                "DELETE FROM customers WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }
}
