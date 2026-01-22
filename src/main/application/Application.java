package application;

<<<<<<< HEAD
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
=======
import java.util.*;
import org.apache.logging.log4j.*;

import runnables.*;

/**
 * Class with static {@code main()}-method that starts the program.
 * <p>
 * Creates instance of itself and of class {@link ApplicationContext},
 * where it invokes the {@code startup(args, log)} method. During
 * startup, the {@code log4j2} logging system is initialized and file
 * {@code 'application.properties'} is located on the {@code CLASSPATH}
 * and loaded into {@link Properties}.
 * <p>
 * Then, method {@code run(ApplicationContext context)} is invoked on
 * instances that implement the {@link Runnable} interface.
 */
public class Application {

    /**
     * Container holding objects shared accross the application
     */
    private final ApplicationContext context;


    /**
     * Private constructor.
     */
    private Application() {
        this.context = new ApplicationContext(this);
        this.context.log().trace("Application instance created");
    }

    /**
     * Static {@code main()} - method as entry point for the Java VM.
     * @param args arguments passed from the command line
     */
    public static void main(String[] args) {
        var application = new Application();
        var context = application.context;
        Logger log = context.log();
        if(context.startup(args)) {
            // application.run();
            // 
            log.trace("Application.context startup() passed");
            // 
            // print greeting message
            if( ! context.matchProperty("application.greeting", "false")) {
                String module = Optional.ofNullable(Application.class.getModule().getName()).map(m -> " (modular)").orElse("");
                String name = Optional.ofNullable((String)context.properties().get("application.name")).orElse("program");
                String msg = String.format("%s%s", name, module);
                context.log().trace("print greeting message: " + msg);
                System.out.println(msg);
            }
            // 
            // launch runnables found under the {@code 'application.run'} property
            for(String rn : Optional.ofNullable((String)context.properties().get("application.run"))
                .orElseGet(() -> "no property").split("[,;]")
            ) {
                rn = rn.trim();
                if(rn.contains(" ")) {
                    context.log().info(String.format("no property 'application.run' found in '%s'", context.propertyFile()));
                } else {
                    Runnable runnable = null;
                    switch(rn) {
                        case "RunCustomerDemo": runnable = new RunCustomerDemo(); break;
                        case "RunDatamodelDemo": runnable = new RunDatamodelDemo(); break;
                    }
                    if(runnable != null) {
                        context.log().info(String.format("executing: '%s.class'", runnable.getClass().getSimpleName()));
                        runnable.run(context);
                    } else {
                        context.log().info(String.format("no runnable class: '%s' found from 'application.run'", rn));
                    }
                }
            }
        // 
        } else {
            application.context.log().error("Application.context startup() failed");
        }
    }
}
>>>>>>> se1-repo/c3-datamodel
