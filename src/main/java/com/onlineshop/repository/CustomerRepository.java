package com.onlineshop.repository;

import com.onlineshop.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerRepository {

    private final JdbcTemplate jdbcTemplate;

    public CustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Customer> customerRowMapper = (rs, rowNum) ->
            new Customer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone")
            );

    public List<Customer> findAll() {
        return jdbcTemplate.query("SELECT * FROM customers", customerRowMapper);
    }

    public Customer findById(int id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM customers WHERE id = ?",
                customerRowMapper,
                id
        );
    }

    public int save(Customer customer) {
        String sql = "INSERT INTO customers (name, email, phone) VALUES (?, ?, ?)";
        return jdbcTemplate.update(
                sql,
                customer.getName(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}