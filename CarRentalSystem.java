import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Represents a single car in the rental system.
 * This class holds all the properties of a car and includes methods for payment processing.
 */
class Car {
    // --- Attributes ---
    private String make;
    private String model;
    private int year;
    private double dailyPrice;
    private String colour;
    private boolean isAvailable;

    // --- Constructor ---
    public Car(String make, String model, int year, double dailyPrice, String colour, boolean isAvailable) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.dailyPrice = dailyPrice;
        this.colour = colour;
        this.isAvailable = isAvailable;
    }

    // --- Getters and Setters ---
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getDailyPrice() { return dailyPrice; }
    public String getColour() { return colour; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }

    /**
     * Displays the car's details in a formatted way.
     */
    public void displayCarDetails() {
        System.out.printf("  %-10s | %-15s | %-5d | %-10s | Rs. %.2f/day%n",
                this.make, this.model, this.year, this.colour, this.dailyPrice);
    }

    /**
     * Simulates the payment process for a car rental.
     * @param totalAmount The total amount to be paid.
     * @return true if payment is successful, false otherwise.
     */
    public boolean processPayment(double totalAmount) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n===== Payment Portal =====");
        System.out.printf("Net Payable Amount: Rs. %.2f%n", totalAmount);
        System.out.println("[1] Credit/Debit Card");
        System.out.println("[2] UPI Payment");
        System.out.print("Enter Choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1: // Card Payment
                System.out.print("Enter Card Number (16 digits): ");
                String cardNum = scanner.nextLine();
                System.out.print("Enter Card Holder Name: ");
                String holderName = scanner.nextLine();
                System.out.print("Enter Expiry (MM/YY): ");
                String expiry = scanner.nextLine();
                System.out.print("Enter CVV (3 digits): ");
                String cvv = scanner.nextLine();

                if (cardNum.length() == 16 && cvv.length() == 3) {
                    System.out.println("\nPayment of Rs. " + totalAmount + " is successful!");
                    return true;
                } else {
                    System.out.println("\nPayment Failed! Invalid card details.");
                    return false;
                }

            case 2: // UPI Payment
                System.out.print("Enter UPI ID (e.g., yourname@okhdfc): ");
                String upiId = scanner.nextLine();
                System.out.print("Enter UPI Pin (4 digits): ");
                String upiPin = scanner.nextLine();

                if (upiPin.length() == 4) {
                    System.out.println("\nPayment of Rs. " + totalAmount + " is successful!");
                    return true;
                } else {
                    System.out.println("\nPayment Failed! Invalid PIN.");
                    return false;
                }

            default:
                System.out.println("Invalid payment option selected. Payment failed.");
                return false;
        }
    }
}

/**
 * The main class for the Car Rental System application.
 * This class handles all user interactions, menus, and business logic.
 */
public class CarRentalSystem {
    // A list to store all the cars in the system. Using ArrayList for flexibility.
    private static ArrayList<Car> cars = new ArrayList<>();

    public static void main(String[] args) {
        // Populate the system with some initial cars.
        populateInitialCars();

        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n==================================");
            System.out.println("   Welcome to Car Rental System   ");
            System.out.println("==================================");
            System.out.println("[1] Admin Login");
            System.out.println("[2] Customer");
            System.out.println("[3] Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                switch (choice) {
                    case 1:
                        adminMenu(scanner);
                        break;
                    case 2:
                        customerMenu(scanner);
                        break;
                    case 3:
                        System.out.println("Thank you for using the Car Rental System. Goodbye!");
                        return; // Exit the application
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }

    /**
     * Displays the menu for the admin and handles admin-specific actions.
     */
    private static void adminMenu(Scanner scanner) {
        System.out.print("\nEnter Admin User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        // Simple authentication
        if (!"admin".equals(userId) || !"admin123".equals(password)) {
            System.out.println("\nWrong ID or Password! Access denied.");
            return;
        }
        System.out.println("\nAdmin Login Successful!");

        int adminChoice;
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("[1] List All Cars");
            System.out.println("[2] Add a New Car");
            System.out.println("[3] Delete a Car Record");
            System.out.println("[4] See Rented Cars");
            System.out.println("[5] Modify Car Rental Price");
            System.out.println("[6] Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                adminChoice = scanner.nextInt();
                scanner.nextLine();

                switch (adminChoice) {
                    case 1:
                        listCars(false); // false = show all cars
                        break;
                    case 2:
                        addNewCar(scanner);
                        break;
                    case 3:
                        deleteCar(scanner);
                        break;
                    case 4:
                        listRentedCars();
                        break;
                    case 5:
                        modifyCarPrice(scanner);
                        break;
                    case 6:
                        return; // Exit admin menu
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Displays the menu for the customer and handles customer-specific actions.
     */
    private static void customerMenu(Scanner scanner) {
        int customerChoice;
        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("[1] List Available Cars");
            System.out.println("[2] Rent a Car");
            System.out.println("[3] Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                customerChoice = scanner.nextInt();
                scanner.nextLine();

                switch (customerChoice) {
                    case 1:
                        listCars(true); // true = show available cars only
                        break;
                    case 2:
                        rentCar(scanner);
                        break;
                    case 3:
                        return; // Exit customer menu
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Adds predefined cars to the system at the start.
     */
    private static void populateInitialCars() {
        cars.add(new Car("Suzuki", "Swift", 2022, 1200.00, "White", true));
        cars.add(new Car("Suzuki", "Dzire", 2023, 1300.00, "Blue", true));
        cars.add(new Car("Toyota", "Fortuner", 2022, 3500.00, "Black", true));
        cars.add(new Car("Toyota", "Innova", 2021, 3000.00, "Silver", false)); // Rented
        cars.add(new Car("Mahindra", "Thar", 2023, 2800.00, "Red", true));
        cars.add(new Car("Mahindra", "XUV700", 2022, 3200.00, "Grey", true));
    }
    
    /**
     * Lists cars based on availability.
     * @param availableOnly If true, lists only available cars. Otherwise, lists all.
     */
    private static void listCars(boolean availableOnly) {
        System.out.println("\n--- Car Listing ---");
        System.out.println("------------------------------------------------------------------");
        System.out.printf("  %-10s | %-15s | %-5s | %-10s | %-15s%n", "Make", "Model", "Year", "Colour", "Price");
        System.out.println("------------------------------------------------------------------");
        
        boolean found = false;
        for (Car car : cars) {
            if (availableOnly && car.isAvailable()) {
                car.displayCarDetails();
                found = true;
            } else if (!availableOnly) {
                car.displayCarDetails();
                found = true;
            }
        }

        if (!found && availableOnly) {
            System.out.println("No cars are currently available for rent.");
        }
        System.out.println("------------------------------------------------------------------");
    }

    /**
     * Lists only the cars that are currently rented.
     */
    private static void listRentedCars() {
        System.out.println("\n--- Rented Cars ---");
        System.out.println("------------------------------------------------------------------");
        boolean found = false;
        for (Car car : cars) {
            if (!car.isAvailable()) {
                car.displayCarDetails();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No cars are currently rented out.");
        }
        System.out.println("------------------------------------------------------------------");
    }
    
    /**
     * Handles the logic for adding a new car to the system.
     */
    private static void addNewCar(Scanner scanner) {
        try {
            System.out.println("\n--- Add New Car ---");
            System.out.print("Make of Car: ");
            String make = scanner.nextLine();
            System.out.print("Model of Car: ");
            String model = scanner.nextLine();
            System.out.print("Manufacturing Year: ");
            int year = scanner.nextInt();
            System.out.print("Colour of Car: ");
            scanner.nextLine(); // consume newline
            String colour = scanner.nextLine();
            System.out.print("Rental Price per Day: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); // consume newline

            cars.add(new Car(make, model, year, price, colour, true));
            System.out.println("\nCar Added Successfully!");

        } catch (InputMismatchException e) {
            System.out.println("Invalid input type. Please try again.");
            scanner.nextLine(); // Clear buffer
        }
    }

    /**
     * Handles the logic for deleting a car from the system.
     */
    private static void deleteCar(Scanner scanner) {
        System.out.println("\n--- Delete Car Record ---");
        listCars(false); // Show all cars with their indices
        System.out.print("Enter the index of the car to delete (starting from 0): ");
        try {
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index >= 0 && index < cars.size()) {
                cars.remove(index);
                System.out.println("Car Deleted Successfully!");
            } else {
                System.out.println("Invalid index.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid index number.");
            scanner.nextLine();
        }
    }

    /**
     * Handles the logic for modifying a car's rental price.
     */
    private static void modifyCarPrice(Scanner scanner) {
        System.out.println("\n--- Modify Car Price ---");
        listCars(false);
        System.out.print("Enter the index of the car to modify (starting from 0): ");
        try {
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index >= 0 && index < cars.size()) {
                Car carToModify = cars.get(index);
                System.out.printf("Current price for %s %s is Rs. %.2f%n", carToModify.getMake(), carToModify.getModel(), carToModify.getDailyPrice());
                System.out.print("Enter new rental price per day: ");
                double newPrice = scanner.nextDouble();
                scanner.nextLine();

                carToModify.setDailyPrice(newPrice);
                System.out.println("Price modified successfully!");
            } else {
                System.out.println("Invalid index.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            scanner.nextLine();
        }
    }

    /**
     * Handles the complete workflow for a customer renting a car.
     */
    private static void rentCar(Scanner scanner) {
        System.out.println("\n--- Rent a Car ---");
        listCars(true); // Show available cars
        System.out.print("Enter the index of the car you want to rent (starting from 0): ");
        try {
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index >= 0 && index < cars.size()) {
                Car selectedCar = cars.get(index);
                if (selectedCar.isAvailable()) {
                    System.out.print("Enter your first name: ");
                    String firstName = scanner.nextLine();
                    System.out.print("Enter your last name: ");
                    String lastName = scanner.nextLine();
                    System.out.print("Enter your mobile number: ");
                    String mobile = scanner.nextLine();
                    
                    System.out.print("Enter rental period (in days): ");
                    int days = scanner.nextInt();
                    scanner.nextLine();

                    double totalAmount = selectedCar.getDailyPrice() * days;

                    System.out.println("\n--- Rental Information ---");
                    System.out.println("Name: " + firstName + " " + lastName);
                    System.out.println("Mobile Number: " + mobile);
                    System.out.println("Car: " + selectedCar.getMake() + " " + selectedCar.getModel());
                    System.out.println("Rental Period: " + days + " days");
                    System.out.printf("Total Amount: Rs. %.2f%n", totalAmount);

                    if (selectedCar.processPayment(totalAmount)) {
                        selectedCar.setAvailable(false);
                        System.out.println("\nRental confirmed! Enjoy your ride.");
                    } else {
                        System.out.println("\nRental could not be confirmed due to payment failure.");
                    }
                } else {
                    System.out.println("Sorry, the selected car is not available.");
                }
            } else {
                System.out.println("Invalid car index selected.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please start again.");
            scanner.nextLine();
        }
    }
}