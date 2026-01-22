package application;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import datamodel.Order;

public class OrderRepository {

    private final Map<Long, Order> orders = new HashMap<>();

    public void addOrder(Order order) {
        if (order != null && order.getId() > 0) {
            orders.put(order.getId(), order);
        }
    }

    public Order findById(long id) {
        return orders.get(id);
    }

    public Collection<Order> findAll() {
        return orders.values();
    }

    public int count() {
        return orders.size();
    }

    public double totalRevenue() {
        double total = 0;
        for (Order order : orders.values()) {
            total += order.calculateTotal();
        }
        return total;
    }
}
