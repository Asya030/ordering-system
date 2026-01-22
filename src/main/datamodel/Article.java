package datamodel;

public record Article(
        String id,
        String description,
        long unit_price,
        boolean reduced_VAT
) {
    public Article(String id, String description, long unit_price) {
        this(id, description, unit_price, false);
    }
}
