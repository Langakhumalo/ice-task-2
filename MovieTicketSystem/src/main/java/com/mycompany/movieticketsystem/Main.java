package com.mycompany.movieticketsystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SMART MOVIE THEATRE TICKET SYSTEM ===");
        System.out.println();
        
        // Ask user for number of tickets
        System.out.print("Enter number of tickets (1-10): ");
        int numberOfTickets = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        // Ask user for ticket type
        System.out.print("Enter ticket type (Adult/Child/Student/VIP): ");
        String ticketType = scanner.nextLine();
        
        try {
            // Create Ticket object
            Ticket ticket = new Ticket(numberOfTickets, ticketType);
            
            // Calculate total price
            double totalPrice = ticket.calculateTotal();
            
            // Display total price
            System.out.println();
            System.out.println("=== TICKET SUMMARY ===");
            System.out.println("Number of tickets: " + numberOfTickets);
            System.out.println("Ticket type: " + ticketType);
            System.out.printf("Total price: R%.2f%n", totalPrice);
            
            // Display total revenue collected
            System.out.printf("Total revenue collected so far: R%.2f%n", 
                Ticket.getTotalRevenue());
            
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        scanner.close();
    }
}