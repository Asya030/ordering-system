package application;

import org.apache.logging.log4j.*;

/**
 * Main Application Class for the Ordering System
 */
public class Application {
    
    private final Logger log = LogManager.getLogger("app-logger");
    
    private CustomerRepository customerRepo;
    private ArticleRepository articleRepo;
    private OrderRepository orderRepo;

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Application app = new Application();
        app.run(args);
    }

    /**
     * Constructor
     */
    public Application() {
        this.customerRepo = new CustomerRepository();
        this.articleRepo = new ArticleRepository();
        this.orderRepo = new OrderRepository();
    }

    /**
     * Run the application
     */
    public void run(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("SE-1 Ordering System");
        System.out.println("=".repeat(70));
        
        // Initialize demo data
        initializeDemoData();
        
        // Display data
        displayCustomers();
        displayArticles();
        displayOrders();
        
        // Display statistics
        displayStatistics();
    }

    /**
     * Initialize demo data
     */
    private void initializeDemoData() {
        System.out.println("\n[INFO] Initializing demo data...\n");
        
        // Create customers
        Customer c1 = new Customer("C001", "Max Mustermann");
        c1.addContact("max@example.com");
        c1.addContact("+49 123 456789");
        customerRepo.addCustomer(c1);
        
        Customer c2 = new Customer("C002", "Erika Musterfrau");
        c2.addContact("erika@example.com");
        customerRepo.addCustomer(c2);
        
        Customer c3 = new Customer("C003", "Hans Schmidt");
        c3.addContact("hans@example.com");
        customerRepo.addCustomer(c3);
        
        // Create articles
        articleRepo.addArticle(new Article("A001", "Laptop Dell XPS 15", 1299.99));
        articleRepo.addArticle(new Article("A002", "USB-C Hub", 49.99));
        articleRepo.addArticle(new Article("A003", "Wireless Mouse", 29.99));
        articleRepo.addArticle(new Article("A004", "Mechanical Keyboard", 89.99));
        articleRepo.addArticle(new Article("A005", "Monitor 27 inch", 349.99));
        
        // Create orders
        Order order1 = new Order("O001", c1);
        order1.addItem(articleRepo.findById("A001"), 1);
        order1.addItem(articleRepo.findById("A002"), 2);
        order1.addItem(articleRepo.findById("A003"), 1);
        orderRepo.addOrder(order1);
        
        Order order2 = new Order("O002", c2);
        order2.addItem(articleRepo.findById("A004"), 1);
        order2.addItem(articleRepo.findById("A005"), 2);
        orderRepo.addOrder(order2);
        
        Order order3 = new Order("O003", c1);
        order3.addItem(articleRepo.findById("A003"), 3);
        orderRepo.addOrder(order3);
        
        System.out.println("✓ Demo data initialized successfully!\n");
    }

    /**
     * Display all customers
     */
    private void displayCustomers() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("CUSTOMERS (" + customerRepo.count() + ")");
        System.out.println("=".repeat(70));
        
        for (Customer customer : customerRepo.findAll()) {
            System.out.println(customer);
        }
    }

    /**
     * Display all articles
     */
    private void displayArticles() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ARTICLES (" + articleRepo.count() + ")");
        System.out.println("=".repeat(70));
        
        for (Article article : articleRepo.findAll()) {
            System.out.println(article);
        }
    }

    /**
     * Display all orders
     */
    private void displayOrders() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ORDERS (" + orderRepo.count() + ")");
        System.out.println("=".repeat(70));
        
        for (Order order : orderRepo.findAll()) {
            System.out.println();
            order.printOrder();
        }
    }

    /**
     * Display statistics
     */
    private void displayStatistics() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("STATISTICS");
        System.out.println("=".repeat(70));
        System.out.println("Total Customers: " + customerRepo.count());
        System.out.println("Total Articles: " + articleRepo.count());
        System.out.println("Total Orders: " + orderRepo.count());
        System.out.printf("Total Revenue: %.2f€%n", orderRepo.calculateTotalRevenue());
        System.out.println("=".repeat(70));
    }
}