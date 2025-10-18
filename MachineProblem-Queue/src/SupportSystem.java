import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class SupportSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Ticket> ticketQueue = new LinkedList<>();

        System.out.println("Welcome to the IT Support Ticketing System!\n");
        System.out.println("--- Enter Ticket Details ---");

        // Loop to get 3 ticket inputs from the user
        for (int i = 1; i <= 3; i++) {
            System.out.println("Please enter details for ticket " + i + " of 3.");
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Describe your issue: ");
            String issue = scanner.nextLine();

            // Create a new Ticket object and add it to the queue
            Ticket newTicket = new Ticket(name, issue);
            ticketQueue.add(newTicket);
            System.out.println();
        }

        System.out.println("-------------------------------------------");
        System.out.println("All tickets have been logged.");
        System.out.println("There are " + ticketQueue.size() + " tickets waiting in the queue.");
        System.out.println("-------------------------------------------\n");

        // Simulate resolving the first two tickets
        System.out.println("--- Processing Tickets ---");
        for (int i = 0; i < 2; i++) {
            if (!ticketQueue.isEmpty()) {
                Ticket currentTicket = ticketQueue.remove();
                System.out.println("Resolving: " + currentTicket);
            }
        }

        System.out.println("-------------------------------------------\n");
        System.out.println("All done for now.");
        System.out.println("Remaining tickets in queue: " + ticketQueue);
        scanner.close();
    }
}
