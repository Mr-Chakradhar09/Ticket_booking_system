package ticket_booking_system;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class MainClass {
    private static String file_Name = "C://test_files//ticketBookingSystem.dat";
    private static Scanner scanner = new Scanner(System.in);
    private static TicketBookingSystem system = new TicketBookingSystem();
    ArrayList<TicketBookingSystem> ticketBookingSystems = loadDataFromTheFile();

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n========== TICKET BOOKING SYSTEM ==========");
            System.out.println("1. Create User");
            System.out.println("2. Show All Users");
            System.out.println("3. Book Ticket");
            System.out.println("4. Show Journey by Ticket ID");
            System.out.println("5. Search Tickets by User ID");
            System.out.println("6. Change Boarding Point");
            System.out.println("7. Change Destination Point");
            System.out.println("8. Cancel Ticket");
            System.out.println("9. Delete User Account");
            System.out.println("10. View All Tickets");
            System.out.println("11. Exit");
            System.out.println("===========================================");
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        createUser();
                        break;
                    case 2:
                        system.showUsers();
                        break;
                    case 3:
                        bookTicket();
                        break;
                    case 4:
                        showJourneyByTicketId();
                        break;
                    case 5:
                        searchTicketsByUserId();
                        break;
                    case 6:
                        changeBoardingPoint();
                        break;
                    case 7:
                        changeDestinationPoint();
                        break;
                    case 8:
                        cancelTicket();
                        break;
                    case 9:
                        deleteAccount();
                        break;
                    case 10:
                        system.viewAllTickets();
                        break;
                    case 11:
                        saveDataToFile(system);
                        exit = true;
                        System.out.println("Thank you for using Ticket Booking System!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter a number between 1-11.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
        scanner.close();
    }

    private static void createUser() {
        System.out.println("\n--- CREATE USER ---");

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Gender (M/F/O): ");
        char gender = scanner.next().charAt(0);
        scanner.nextLine(); // Consume newline

        User user = new User(userId, name, email, phone, gender);
        system.createUser(user);
    }

    private static void bookTicket() {
        System.out.println("\n--- BOOK TICKET ---");

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Distance (km): ");
        int distance = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Boarding Point: ");
        String boardingPoint = scanner.nextLine();

        System.out.print("Enter Destination Point: ");
        String destinationPoint = scanner.nextLine();

        System.out.print("Enter Seat Number: ");
        int seatNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Ticket ticket = new Ticket(distance, boardingPoint, destinationPoint, seatNo);
        system.bookTicket(userId, ticket);
    }

    private static void showJourneyByTicketId() {
        System.out.println("\n--- SHOW JOURNEY BY TICKET ID ---");

        System.out.print("Enter Ticket ID: ");
        int ticketId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        system.showJourneyByTicketId(ticketId);
    }

    private static void searchTicketsByUserId() {
        System.out.println("\n--- SEARCH TICKETS BY USER ID ---");

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        system.searchTicketsByUserId(userId);
    }

    private static void changeBoardingPoint() {
        System.out.println("\n--- CHANGE BOARDING POINT ---");

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Ticket ID: ");
        int ticketId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter New Boarding Point: ");
        String newBoardingPoint = scanner.nextLine();

        system.changeBoardingPoint(userId, ticketId, newBoardingPoint);
    }

    private static void changeDestinationPoint() {
        System.out.println("\n--- CHANGE DESTINATION POINT ---");

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Ticket ID: ");
        int ticketId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter New Destination Point: ");
        String newDestinationPoint = scanner.nextLine();

        system.changeDestinationPoint(userId, ticketId, newDestinationPoint);
    }

    private static void cancelTicket() {
        System.out.println("\n--- CANCEL TICKET ---");

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Ticket ID: ");
        int ticketId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        system.cancelTicket(userId, ticketId);
    }

    private static void deleteAccount() {
        System.out.println("\n--- DELETE ACCOUNT ---");

        System.out.print("Enter User ID to delete: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        system.deleteAccount(userId);
    }

    // loading data from the file
    public static ArrayList<TicketBookingSystem> loadDataFromTheFile(){
        File file = new File(file_Name);
        if (!file.exists()){
            return new ArrayList<>();
        }
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file_Name));
            return (ArrayList<TicketBookingSystem>) ois.readObject();
        } catch (ClassNotFoundException |IOException e) {
            System.out.println("error saving the data : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // saving data to the file
    public static void saveDataToFile(TicketBookingSystem ticketBookingSystems){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file_Name));
            oos.writeObject(ticketBookingSystems);
            System.out.println("data saved successfully");
        } catch (IOException e){
            System.out.println("Error saving data : " + e.getMessage());
        }
    }
}
