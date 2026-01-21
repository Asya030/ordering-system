package application;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

/**
 * Repository for managing orders.
 */
public class OrderRepository {
    private Map<String, Order> orders;

    public OrderRepository() {
        this.orders = new HashMap<>();
    }

    /**
     * Add an order
     */
    public void addOrder(Order order) {
        if (order != null && order.getId() != null) {
            orders.put(order.getId(), order);
        }
    }

    /**
     * Find order by ID
     */
    public Order findById(String id) {
        return orders.get(id);
    }

    /**
     * Get all orders
     */
    public Collection<Order> findAll() {
        return orders.values();
    }

    /**
     * Remove order
     */
    public void removeOrder(String id) {
        orders.remove(id);
    }

    /**
     * Get number of orders
     */
    public int count() {
        return orders.size();
    }

    /**
     * Calculate total revenue from all orders
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Order order : orders.values()) {
            total += order.calculateTotal();
        }
        return total;
    }
}