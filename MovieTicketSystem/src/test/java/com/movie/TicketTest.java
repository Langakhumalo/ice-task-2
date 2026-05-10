package com.movie;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TicketTest {
    
    private Ticket ticket;
    
    @BeforeEach
    void setUp() {
        // Reset total revenue before each test
        // Note: In a real scenario, you might want to add a reset method
    }
    
    // Test 1: Use assertTrue for valid ticket numbers (1-10)
    @Test
    void testValidTicketNumbers() {
        // Test all valid numbers from 1 to 10
        for (int i = 1; i <= 10; i++) {
            assertDoesNotThrow(() -> {
                Ticket t = new Ticket(i, "Adult");
                assertEquals(i, t.getNumberOfTickets());
            });
        }
    }
    
    // Test 2: Use assertFalse for invalid numbers (e.g., 0, 11)
    @Test
    void testInvalidTicketNumbers() {
        // Test invalid numbers below range
        assertThrows(IllegalArgumentException.class, () -> {
            new Ticket(0, "Adult");
        });
        
        // Test invalid numbers above range
        assertThrows(IllegalArgumentException.class, () -> {
            new Ticket(11, "Adult");
        });
        
        // Test negative numbers
        assertThrows(IllegalArgumentException.class, () -> {
            new Ticket(-5, "Adult");
        });
    }
    
    // Test 3: Use assertEquals to test total calculations
    @Test
    void testTotalCalculations() {
        // Test 1: 2 tickets (Adult)
        Ticket ticket1 = new Ticket(2, "Adult");
        double result1 = ticket1.calculateTotal();
        // 2 * R75 = R150
        assertEquals(150.0, result1, 0.01);
        
        // Test 2: 6 tickets (Adult with discount)
        Ticket ticket2 = new Ticket(6, "Adult");
        double result2 = ticket2.calculateTotal();
        // 6 * R75 = R450 - (6 * R10) = R390, then apply cap (R600)
        // R390 is less than R600, so result = R390
        assertEquals(390.0, result2, 0.01);
        
        // Test 3: 3 tickets (Child with 50% discount)
        Ticket ticket3 = new Ticket(3, "Child");
        double result3 = ticket3.calculateTotal();
        // 3 * R75 = R225, no bulk discount, then apply 50% discount = R112.50
        assertEquals(112.5, result3, 0.01);
        
        // Test 4: 4 tickets (VIP with 40% surcharge)
        Ticket ticket4 = new Ticket(4, "VIP");
        double result4 = ticket4.calculateTotal();
        // 4 * R75 = R300, no bulk discount, then apply 40% surcharge = R420
        assertEquals(420.0, result4, 0.01);
    }
    
    // Additional test for max total cost cap
    @Test
    void testMaxTotalCostCap() {
        // 10 VIP tickets - should be capped at R600
        Ticket ticket = new Ticket(10, "VIP");
        double result = ticket.calculateTotal();
        // Without cap: 10 * R75 = R750 - (10 * R10) = R650, then 40% surcharge = R910
        // With cap: R600
        assertEquals(600.0, result, 0.01);
    }
    
    // Additional test for invalid ticket type
    @Test
    void testInvalidTicketType() {
        assertThrows(IllegalArgumentException.class, () -> {
            Ticket ticket = new Ticket(3, "Invalid");
            ticket.calculateTotal();
        });
    }
}