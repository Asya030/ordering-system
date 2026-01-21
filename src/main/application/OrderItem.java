package application;

/**
 * Represents an item in an order (article + quantity).
 */
public class OrderItem {
    private Article article;
    private int quantity;

    /**
     * Constructor
     */
    public OrderItem(Article article, int quantity) {
        this.article = article;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }

    /**
     * Calculate total price for this order item
     */
    public double calculateItemTotal() {
        return article.getUnitPrice() * quantity;
    }

    @Override
    public String toString() {
        return "OrderItem{article=" + article.getDescription() + 
               ", quantity=" + quantity + 
               ", total=" + String.format("%.2f", calculateItemTotal()) + "€}";
    }
}