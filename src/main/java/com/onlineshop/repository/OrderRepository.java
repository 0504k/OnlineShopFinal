
package com.onlineshop.repository;

import com.onlineshop.model.Order;
import com.onlineshop.model.OrderItem;
import com.onlineshop.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Statement;
import java.util.List;

@Repository
public class OrderRepository {

    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Order> orderRowMapper = (rs, rowNum) -> {
        Customer customer = new Customer(
                rs.getInt("customer_id"),
                rs.getString("customer_name"),
                rs.getString("email"),
                rs.getString("phone")
        );

        return new Order(
                rs.getInt("id"),
                customer,
                rs.getBigDecimal("total_amount"),
                rs.getString("status"),
                rs.getTimestamp("order_date").toLocalDateTime()
        );
    };

    public List<Order> findAll() {
        String sql = """
                SELECT o.*, c.name AS customer_name, c.email, c.phone
                FROM orders o
                LEFT JOIN customers c ON o.customer_id = c.id
                """;

        return jdbcTemplate.query(sql, orderRowMapper);
    }

    public Order findById(int id) {
        String sql = """
                SELECT o.*, c.name AS customer_name, c.email, c.phone
                FROM orders o
                LEFT JOIN customers c ON o.customer_id = c.id
                WHERE o.id = ?
                """;

        return jdbcTemplate.queryForObject(sql, orderRowMapper, id);
    }

    public int save(Order order) {
        String sql = """
                INSERT INTO orders (customer_id, total_amount, status, order_date)
                VALUES (?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            var statement = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            statement.setInt(1, order.getCustomer().getId());
            statement.setBigDecimal(2, order.getTotalAmount());
            statement.setString(3, order.getStatus());
            statement.setTimestamp(
                    4,
                    java.sql.Timestamp.valueOf(order.getOrderDate())
            );

            return statement;
        }, keyHolder);

        if (keyHolder.getKey() == null) {
            throw new IllegalStateException("Could not generate order ID");
        }

        return keyHolder.getKey().intValue();
    }

    public void saveOrderItems(int orderId, List<OrderItem> items) {
        String sql = """
                INSERT INTO order_items (order_id, product_id, quantity, price)
                VALUES (?, ?, ?, ?)
                """;

        for (OrderItem item : items) {
            jdbcTemplate.update(
                    sql,
                    orderId,
                    item.getProduct().getId(),
                    item.getQuantity(),
                    item.getPrice()
            );
        }
    }

    public int updateStatus(int id, String status) {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";
        return jdbcTemplate.update(sql, status, id);
    }

    public int deleteById(int id) {
        return jdbcTemplate.update(
                "DELETE FROM orders WHERE id = ?", id
        );
    }
}
