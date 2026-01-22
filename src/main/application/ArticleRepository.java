package application;

import datamodel.Article;
import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

/**
 * Repository for managing articles.
 */
public class ArticleRepository {
    private Map<String, Article> articles;

    public ArticleRepository() {
        this.articles = new HashMap<>();
    }

    /**
     * Add an article
     */
    public void addArticle(Article article) {
        if (article != null && article.id() != null) {
            articles.put(article.id(), article);
        }
    }

    /**
     * Find article by ID
     */
    public Article findById(String id) {
        return articles.get(id);
    }

    /**
     * Get all articles
     */
    public Collection<Article> findAll() {
        return articles.values();
    }

    /**
     * Remove article
     */
    public void removeArticle(String id) {
        articles.remove(id);
    }

    /**
     * Get number of articles
     */
    public int count() {
        return articles.size();
    }
}