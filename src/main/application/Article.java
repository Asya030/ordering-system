package application;

/**
 * Represents an article that can be ordered.
 */
public class Article {
    private String id;
    private String description;
    private double unitPrice;

    /**
     * Constructor
     */
    public Article(String id, String description, double unitPrice) {
        this.id = id;
        this.description = description;
        this.unitPrice = unitPrice;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice >= 0) {
            this.unitPrice = unitPrice;
        }
    }

    @Override
    public String toString() {
        return "Article{id='" + id + "', description='" + description + 
               "', unitPrice=" + String.format("%.2f", unitPrice) + "€}";
    }
}