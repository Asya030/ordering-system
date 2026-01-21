package application;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer order.
 */
public class Order {
    private String id;
    private Customer customer;
    private LocalDateTime creationDate;
    private List<OrderItem> items;

    /**
     * Constructor
     */
    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.creationDate = LocalDateTime.now();
        this.items = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    /**
     * Add an item to the order
     */
    public void addItem(Article article, int quantity) {
        if (article != null && quantity > 0) {
            OrderItem item = new OrderItem(article, quantity);
            items.add(item);
        }
    }

    /**
     * Remove an item from the order
     */
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    /**
     * Calculate total price of the order
     */
    public double calculateTotal() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.calculateItemTotal();
        }
        return total;
    }

    /**
     * Get formatted creation date
     */
    public String getFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return creationDate.format(formatter);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order{id='").append(id).append("'");
        sb.append(", customer=").append(customer.getName());
        sb.append(", date=").append(getFormattedDate());
        sb.append(", items=").append(items.size());
        sb.append(", total=").append(String.format("%.2f", calculateTotal())).append("€}");
        return sb.toString();
    }

    /**
     * Print detailed order information
     */
    public void printOrder() {
        System.out.println("=".repeat(60));
        System.out.println("ORDER: " + id);
        System.out.println("=".repeat(60));
        System.out.println("Customer: " + customer.getName() + " (ID: " + customer.getId() + ")");
        System.out.println("Date: " + getFormattedDate());
        System.out.println("-".repeat(60));
        System.out.println("Items:");
        
        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            System.out.printf("  %d. %s (x%d) @ %.2f€ = %.2f€%n",
                i + 1,
                item.getArticle().getDescription(),
                item.getQuantity(),
                item.getArticle().getUnitPrice(),
                item.calculateItemTotal()
            );
        }
        
        System.out.println("-".repeat(60));
        System.out.printf("TOTAL: %.2f€%n", calculateTotal());
        System.out.println("=".repeat(60));
    }
}