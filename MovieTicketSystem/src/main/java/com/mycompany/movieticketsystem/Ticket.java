package com.mycompany.movieticketsystem;

public class Ticket {
    // Private fields
    private int numberOfTickets;
    private String ticketType;
    
    // Static variable for total revenue
    private static double totalRevenue = 0;
    
    // Constants
    private static final double BASE_PRICE = 75.0;
    private static final double MAX_TOTAL_COST = 600.0;
    private static final int DISCOUNT_THRESHOLD = 5;
    private static final double DISCOUNT_PER_TICKET = 10.0;
    
    // Parameterized constructor
    public Ticket(int numberOfTickets, String ticketType) {
        setNumberOfTickets(numberOfTickets);
        setTicketType(ticketType);
    }
    
    // Getters and setters with validation
    public int getNumberOfTickets() {
        return numberOfTickets;
    }
    
    public void setNumberOfTickets(int number) {
        // Validation: numberOfTickets must be between 1 and 10
        if (number >= 1 && number <= 10) {
            this.numberOfTickets = number;
        } else {
            throw new IllegalArgumentException("Number of tickets must be between 1 and 10");
        }
    }
    
    public String getTicketType() {
        return ticketType;
    }
    
    public void setTicketType(String type) {
        this.ticketType = type;
    }
    
    public static double getTotalRevenue() {
        return totalRevenue;
    }
    
    // Method to calculate total (using instance variables)
    public double calculateTotal() {
        double total = calculateTotal(this.numberOfTickets);
        totalRevenue += total;
        return total;
    }
    
    // Overloaded method to calculate total with specified number of tickets
    public double calculateTotal(int number) {
        // First validate the number
        if (number < 1 || number > 10) {
            throw new IllegalArgumentException("Number of tickets must be between 1 and 10");
        }
        
        // Calculate base price with quantity
        double baseTotal = BASE_PRICE * number;
        
        // Apply discount if more than 5 tickets (using if-else)
        double discount = 0;
        if (number > DISCOUNT_THRESHOLD) {
            discount = DISCOUNT_PER_TICKET * number;
        }
        
        double priceAfterDiscount = baseTotal - discount;
        
        // Apply ticket type multiplier using switch statement
        double multiplier = 1.0;
        
        switch (ticketType.toLowerCase()) {
            case "adult":
                multiplier = 1.0;
                break;
            case "child":
                multiplier = 0.5;  // 50% discount
                break;
            case "student":
                multiplier = 0.85; // 15% discount
                break;
            case "vip":
                multiplier = 1.4;  // 40% surcharge
                break;
            default:
                throw new IllegalArgumentException("Invalid ticket type: " + ticketType + 
                    ". Valid types: Adult, Child, Student, VIP");
        }
        
        double finalTotal = priceAfterDiscount * multiplier;
        
        // Cap at maximum total cost
        if (finalTotal > MAX_TOTAL_COST) {
            finalTotal = MAX_TOTAL_COST;
        }
        
        return finalTotal;
    }
}