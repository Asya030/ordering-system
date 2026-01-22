package datamodel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private long id;
    private Customer customer;
    private final List<OrderItem> items = new ArrayList<>();

    // ===== Konstruktoren =====

    public Order(long id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    // ===== Getter / Setter =====

      // ===== Record-like API for demo =====

    public long id() {
        return id;
    }
    public long getId() {
    return id;
}


    public Customer customer() {
        return customer;
    }

   public List<OrderItem> items() {
    return items;
}



    // ===== Business =====

    public Order addItem(Article article, int units) {
        if (article == null || units <= 0) return this;
        items.add(new OrderItem(article, units));
        return this;
    }

   public double calculateTotal() {
    double total = 0;
    for (OrderItem item : items) {
        total += item.getArticle().unit_price() * item.getUnitsOrdered();
    }
    return total / 100.0;
}


    // ===== Inner class =====

    public static class OrderItem {
        private final Article article;
        private final int unitsOrdered;

        public OrderItem(Article article, int unitsOrdered) {
            this.article = article;
            this.unitsOrdered = unitsOrdered;
        }

        public Article getArticle() {
            return article;
        }

        public int getUnitsOrdered() {
            return unitsOrdered;
        }

        public double totalPrice() {
            return unitsOrdered * article.unit_price() / 100.0;
        }
    }
}
