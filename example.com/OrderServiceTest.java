package com.example;

import org.junit.jupiter.api.*; // Sab annotations ke liye
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.*;

// Task 4: Ordering enable karne ke liye ye line zaroori hai
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderServiceTest {

    OrderService service = new OrderService();

    @Test
    @Tag("fast")    // Task 4: Grouping (Fast group)
    @Order(1)       // Task 4: Ordering (Sabse pehle ye chalega)
    @DisplayName("Test Zero Amount")
    void should_returnZero_when_amountIsZero() {
        assertEquals(0, service.calculateTotal(0, 0, 25));
    }

    @ParameterizedTest
    @Tag("slow")    // Task 4: Grouping (Slow group kyunki CSV use ho rahi hai)
    @Order(2)       // Task 4: Ordering (Ye doosre number par chalega)
    @CsvFileSource(resources = "/data.csv", numLinesToSkip = 1)
    @DisplayName("CSV Data Driven Test")
    void should_calculateTotal_when_csvDataIsProvided(double price, int qty, int age, double expected) {
        assertEquals(expected, service.calculateTotal(price, qty, age), 0.01);
    }

    @Test
    @Tag("integration") // Task 4: Grouping (Integration group)
    @Order(3)           // Task 4: Ordering (Ye teesre number par chalega)
    @DisplayName("Exception Handling Test")
    void should_throwException_when_invalidInput() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateTotal(-1, 1, 25));
    }
}