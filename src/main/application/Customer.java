package application;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the ordering system.
 */
public class Customer {
    private String id;
    private String name;
    private List<String> contacts;

    /**
     * Constructor
     */
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.contacts = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getContacts() {
        return contacts;
    }

    public void addContact(String contact) {
        if (contact != null && !contact.trim().isEmpty()) {
            this.contacts.add(contact);
        }
    }

    @Override
    public String toString() {
        return "Customer{id='" + id + "', name='" + name + "', contacts=" + contacts + "}";
    }
}