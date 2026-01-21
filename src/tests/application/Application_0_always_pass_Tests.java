package application;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class Application_0_always_pass_Tests
 *
 * @author sgra64
 *
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Application_0_always_pass_Tests {

    /**
     * Test always passing.
     */
    @Test
    @org.junit.jupiter.api.Order(001)
    public void test_001_always_pass() {
        int expected = 1;
        int actual = 1;
        assertEquals(expected, actual);
    }

    /**
     * Another test always passing.
     */
    @Test
    @org.junit.jupiter.api.Order(002)
    public void test_002_always_pass() {
        int expected = 1;
        int actual = 1;
        assertEquals(expected, actual);
    }
}
