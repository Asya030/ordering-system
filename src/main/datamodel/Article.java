package datamodel;

import lombok.Getter;

@Getter
public final class Article {

    private final String id;
    private final String description;
    private final long priceCent;
    private final boolean reducedVAT;

    public Article(String id, String description, long priceCent) {
        this(id, description, priceCent, false);
    }

    public Article(String id, String description, long priceCent, boolean reducedVAT) {
        if (id == null || description == null)
            throw new IllegalArgumentException("argument is null");

        this.id = id;
        this.description = description;
        this.priceCent = priceCent;
        this.reducedVAT = reducedVAT;
    }

    public double getVatRate() {
        return reducedVAT ? 0.07 : 0.19;
    }
}
