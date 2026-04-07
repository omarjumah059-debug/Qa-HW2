package main.najah.test;

import main.najah.code.Product;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@Execution(value = ExecutionMode.CONCURRENT)
@DisplayName("product tests")
public class ProductTest {

    @Test
    @DisplayName("apply discount test")
    void DiscountTest() {
        Product p = new Product("Smartphone", 500);
        p.applyDiscount(20);
        assertEquals(400, p.getFinalPrice());
    }

    @Test
    @DisplayName("invalid discount exception")
    void DiscountErrorTest() {
        Product p = new Product("Tab", 200);
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(70));
    }
}