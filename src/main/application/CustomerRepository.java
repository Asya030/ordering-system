package application;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

/**
 * Repository for managing customers.
 */
public class CustomerRepository {
    private Map<String, Customer> customers;

    public CustomerRepository() {
        this.customers = new HashMap<>();
    }

    /**
     * Add a customer
     */
    public void addCustomer(Customer customer) {
        if (customer != null && customer.getId() != null) {
            customers.put(customer.getId(), customer);
        }
    }

    /**
     * Find customer by ID
     */
    public Customer findById(String id) {
        return customers.get(id);
    }

    /**
     * Get all customers
     */
    public Collection<Customer> findAll() {
        return customers.values();
    }

    /**
     * Remove customer
     */
    public void removeCustomer(String id) {
        customers.remove(id);
    }

    /**
     * Get number of customers
     */
    public int count() {
        return customers.size();
    }
}