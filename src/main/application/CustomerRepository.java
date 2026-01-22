package application;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

import datamodel.Customer;

public class CustomerRepository {

    private Map<Long, Customer> customers;

    public CustomerRepository() {
        this.customers = new HashMap<>();
    }

    public void addCustomer(Customer customer) {
        if (customer != null && customer.getId() > 0) {
            customers.put(customer.getId(), customer);
        }
    }

    public Customer findById(long id) {
        return customers.get(id);
    }

    public Collection<Customer> findAll() {
        return customers.values();
    }

    public void removeCustomer(long id) {
        customers.remove(id);
    }

    public int count() {
        return customers.size();
    }
}
