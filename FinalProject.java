
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.io.*;  // Imports all classes from the java.io package, which provides input and output functionality.
import java.util.Collections;  // Imports the Collections class, which provides utility methods for working with collections.
import java.time.LocalDate;  // Imports the LocalDate class from the java.time package for working with dates without times.
import java.time.LocalDateTime;  // Imports the LocalDateTime class for working with both date and time.
import java.time.LocalTime;  // Imports the LocalTime class for working with time without dates.
import java.time.format.DateTimeParseException;  // Imports the DateTimeParseException class to handle exceptions related to invalid date/time parsing.
import java.util.ArrayList;  // Imports the ArrayList class, which is a resizable array implementation of the List interface.
import java.util.HashMap;  // Imports the HashMap class, which provides a map (key-value pairs) implementation.
import java.util.List;  // Imports the List interface, which defines an ordered collection of elements.
import java.util.Map;  // Imports the Map interface, which defines a collection of key-value pairs.
import java.util.Scanner;  // Imports the Scanner class for reading input from various sources like the console.



public class main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("Pyramids Restaurant", "Giza St", 10);  // Creates a new instance of the Restaurant class, with the name, address, and number of tables.
        ReservationSystem system = new ReservationSystem(restaurant);  // Creates a new ReservationSystem object, passing the restaurant as a parameter.

        // Load reservations from files
        system.loadReservations("reservations.txt");  // Calls the loadReservations method to load reservation data from a file named "reservations.txt".

        Scanner scanner = new Scanner(System.in);  // Creates a new Scanner object to read input from the user via the console.
        System.out.println("Welcome to the Pyramids Restaurant Reservation System");  // Prints a welcome message to the user.

        // Display available slots after the welcome message
        displayAvailableSlots(system);  // Calls the displayAvailableSlots method to show the available slots in the reservation system.

        while (true) {  // Starts an infinite loop, allowing continuous user interaction until manually exited.
            System.out.println("\n1. Add Reservation");  // Displays the first option in the menu: adding a reservation.
            System.out.println("2. View Reservations");  // Displays the second option: viewing existing reservations.
            System.out.println("3. Delete Reservation");  // Displays the third option: deleting an existing reservation.
            System.out.println("4. Edit Reservation");  // Displays the fourth option: editing a reservation.
            System.out.println("5. Save & Exit");  // Displays the fifth option: saving data and exiting the program.
            System.out.print("Choose an option: ");  // Prompts the user to choose an option from the menu.
            int choice = scanner.nextInt();  // Reads the user's menu choice as an integer.
            scanner.nextLine();  // Consumes the newline character left over after reading the integer, allowing for subsequent input to be read correctly.


            if (choice == 1) {  // Checks if the user's choice is to add a reservation (choice 1).
                System.out.print("Enter customer name: ");  // Prompts the user to enter the customer's name.
                String name = scanner.nextLine();  // Reads the customer's name entered by the user.
                System.out.print("Enter customer phone number: ");  // Prompts the user to enter the customer's phone number.
                String phoneNumber = scanner.nextLine();  // Reads the customer's phone number entered by the user.
                System.out.print("Enter reservation date (YYYY-MM-DD): ");  // Prompts the user to enter the reservation date in the specified format.
                LocalDate date = LocalDate.parse(scanner.nextLine());  // Parses the entered date into a LocalDate object.
                System.out.print("Enter reservation time (HH:MM): ");  // Prompts the user to enter the reservation time in the specified format.
                LocalTime time = LocalTime.parse(scanner.nextLine());  // Parses the entered time into a LocalTime object.
                LocalDateTime dateTime = LocalDateTime.of(date, time);  // Combines the date and time into a LocalDateTime object for the reservation.
                System.out.print("Enter number of guests: ");  // Prompts the user to enter the number of guests for the reservation.
                int guests = scanner.nextInt();  // Reads the number of guests entered by the user.
                System.out.print("Enter table number: ");  // Prompts the user to enter the table number for the reservation.
                int tableNumber = scanner.nextInt();  // Reads the table number entered by the user.

                Customer customer = new Customer(name, phoneNumber);  // Creates a new Customer object with the name and phone number.
                Reservation reservation = new Reservation(customer, dateTime, guests, tableNumber);  // Creates a new Reservation object using the customer, dateTime, guests, and table number.
                reservation.setConfirmationCode(system.generateConfirmationCode(customer.getName(), dateTime));  // Generates and sets a confirmation code for the reservation.

                if (system.addReservation(reservation)) {  // Attempts to add the reservation to the system.
                    System.out.println("Reservation added. Confirmation code: " + reservation.getConfirmationCode());  // Prints a success message with the reservation's confirmation code.
                }

            } else if (choice == 2) {  // Checks if the user's choice is to view reservations (choice 2).
                // Check if there are any reservations
                if (system.getReservations().isEmpty()) {  // Checks if the reservation system has no existing reservations.
                    System.out.println("No reservations.");  // Prints a message saying there are no reservations.
                } else {  // If there are reservations, iterate through the list.
                    for (Reservation res : system.getReservations()) {  // Loops through each reservation in the system.
                        System.out.println(res);  // Prints the details of each reservation.
                    }
                }

            } else if (choice == 3) {  // Checks if the user's choice is to delete a reservation (choice 3).
                System.out.print("Enter confirmation code: ");  // Prompts the user to enter the confirmation code of the reservation to delete.
                String confirmationCode = scanner.nextLine();  // Reads the confirmation code entered by the user.

                if (system.deleteReservation(confirmationCode)) {  // Attempts to delete the reservation using the provided confirmation code.
                    System.out.println("Reservation deleted.");  // Prints a success message if the reservation was deleted.
                } else {  // If the reservation was not found.
                    System.out.println("Reservation not found.");  // Prints an error message indicating the reservation was not found.
                }

            } else if (choice == 4) {  // Checks if the user's choice is to edit a reservation (choice 4).
                System.out.print("Enter confirmation code: ");  // Prompts the user to enter the confirmation code of the reservation to edit.
                String confirmationCode = scanner.nextLine();  // Reads the confirmation code entered by the user.

                System.out.print("Enter new reservation date (YYYY-MM-DD): ");  // Prompts the user to enter a new reservation date in the specified format.
                LocalDate newDate = LocalDate.parse(scanner.nextLine());  // Parses the new date entered by the user.
                System.out.print("Enter new reservation time (HH:MM): ");  // Prompts the user to enter a new reservation time in the specified format.
                LocalTime newTime = LocalTime.parse(scanner.nextLine());  // Parses the new time entered by the user.
                LocalDateTime newDateTime = LocalDateTime.of(newDate, newTime);  // Combines the new date and time into a LocalDateTime object.
                System.out.print("Enter new table number: ");  // Prompts the user to enter a new table number for the reservation.
                int newTableNumber = scanner.nextInt();  // Reads the new table number entered by the user.

                if (system.editReservation(confirmationCode, newDateTime, newTableNumber)) {  // Attempts to edit the reservation using the provided confirmation code, new date/time, and new table number.
                    System.out.println("Reservation updated.");  // Prints a success message if the reservation was updated.
                } else {  // If the reservation was not found.
                    System.out.println("Reservation not found.");  // Prints an error message indicating the reservation was not found.
                }

            } else if (choice == 5) {  // Checks if the user's choice is to save and exit (choice 5).
                system.saveReservations("reservations.txt");  // Saves the reservations to a file named "reservations.txt".
                system.saveAvailableSlots("available_slots.txt");  // Saves the available slots to a file named "available_slots.txt".
                System.out.println("Reservations saved. Exiting.");  // Prints a message indicating that the reservations were saved and the program will exit.
                break;  // Exits the while loop, ending the program.
            }

        }
        scanner.close();
    }

    private static void displayAvailableSlots(ReservationSystem system) {  // Defines a static method to display the available slots for reservations.
        System.out.println("\nAvailable Slots:");  // Prints the header "Available Slots" to indicate the start of the list of available slots.

        // Loop through each table and display its available times
        for (int i = 1; i <= system.getRestaurant().getTotalTables(); i++) {  // Loops through each table, from 1 to the total number of tables in the restaurant.
            System.out.println("\nTable " + i + ":");  // Prints the table number, indicating the available slots for that specific table.

            List<LocalDateTime> slots = system.getAvailableSlots(i);  // Retrieves the list of available slots for the current table by calling the system's method.

            if (slots.isEmpty()) {  // Checks if there are no available slots for the current table.
                System.out.println("  No available slots.");  // Prints a message indicating there are no available slots for the current table.
            } else {  // If there are available slots, the following block will execute.
                // Print the available slots for the current table in a formatted way
                for (LocalDateTime slot : slots) {  // Loops through each available slot for the current table.
                    System.out.println("  " + slot.toLocalDate() + " " + slot.toLocalTime());  // Prints the date and time of each available slot in a readable format.
                }
            }
        }
    }
}

class Restaurant {  // Defines the Restaurant class that represents a restaurant with details like name, location, and number of tables.
    private String name;  // Private instance variable to store the name of the restaurant.
    private String location;  // Private instance variable to store the location of the restaurant.
    private int totalTables;  // Private instance variable to store the total number of tables in the restaurant.

    public Restaurant(String name, String location, int totalTables) {  // Constructor that initializes the Restaurant object with name, location, and number of tables.
        this.name = name;  // Sets the restaurant's name using the provided argument.
        this.location = location;  // Sets the restaurant's location using the provided argument.
        this.totalTables = totalTables;  // Sets the total number of tables using the provided argument.
    }

    public int getTotalTables() {  // Public method to retrieve the total number of tables in the restaurant.
        return totalTables;  // Returns the total number of tables.
    }
}

class Customer {  // Defines the Customer class that represents a customer with a name and phone number.
    private String name;  // Private instance variable to store the customer's name.
    private String phoneNumber;  // Private instance variable to store the customer's phone number.

    public Customer(String name, String phoneNumber) {  // Constructor that initializes a Customer object with a name and phone number.
        this.name = name;  // Sets the customer's name using the provided argument.
        this.phoneNumber = phoneNumber;  // Sets the customer's phone number using the provided argument.
    }

    public String getName() {  // Public method to retrieve the customer's name.
        return name;  // Returns the name of the customer.
    }

    public String getPhoneNumber() {  // Public method to retrieve the customer's phone number.
        return phoneNumber;  // Returns the phone number of the customer.
    }

    @Override  // Indicates that the following method overrides the default toString method from the Object class.
    public String toString() {  // Overrides the toString method to provide a custom string representation of the Customer object.
        return name + " (Phone: " + phoneNumber + ")";  // Returns a formatted string containing the customer's name and phone number.
    }
}

class Reservation {  // Defines the Reservation class that represents a reservation for a customer at the restaurant.
    private Customer customer;  // Private instance variable to store the customer making the reservation.
    private LocalDateTime reservationDateTime;  // Private instance variable to store the reservation's date and time.
    private int numberOfGuests;  // Private instance variable to store the number of guests for the reservation.
    private int tableNumber;  // Private instance variable to store the table number assigned to the reservation.
    private String confirmationCode;  // Private instance variable to store the confirmation code for the reservation.

    public Reservation(Customer customer, LocalDateTime reservationDateTime, int numberOfGuests, int tableNumber) {  // Constructor to initialize a Reservation object with customer, date/time, number of guests, and table number.
        this.customer = customer;  // Sets the customer for the reservation using the provided argument.
        this.reservationDateTime = reservationDateTime;  // Sets the reservation date and time using the provided argument.
        this.numberOfGuests = numberOfGuests;  // Sets the number of guests using the provided argument.
        this.tableNumber = tableNumber;  // Sets the table number using the provided argument.
    }

    // Getter and Setter methods for reservationDateTime and tableNumber
    public LocalDateTime getReservationDateTime() {  // Getter method to retrieve the reservation's date and time.
        return reservationDateTime;  // Returns the reservation's date and time.
    }

    public void setReservationDateTime(LocalDateTime reservationDateTime) {  // Setter method to set the reservation's date and time.
        this.reservationDateTime = reservationDateTime;  // Updates the reservation's date and time.
    }

    public int getTableNumber() {  // Getter method to retrieve the table number assigned to the reservation.
        return tableNumber;  // Returns the table number.
    }

    public void setTableNumber(int tableNumber) {  // Setter method to set the table number for the reservation.
        this.tableNumber = tableNumber;  // Updates the table number.
    }

    public void setConfirmationCode(String confirmationCode) {  // Setter method to set the confirmation code for the reservation.
        this.confirmationCode = confirmationCode;  // Updates the confirmation code.
    }

    public String getConfirmationCode() {  // Getter method to retrieve the reservation's confirmation code.
        return confirmationCode;  // Returns the confirmation code.
    }

    public Customer getCustomer() {  // Getter method to retrieve the customer making the reservation.
        return customer;  // Returns the customer object.
    }

    public int getNumberOfGuests() {  // Getter method to retrieve the number of guests for the reservation.
        return numberOfGuests;  // Returns the number of guests.
    }

    @Override  // Indicates that the following method overrides the default toString method from the Object class.
    public String toString() {  // Overrides the toString method to provide a custom string representation of the Reservation object.
        return "Reservation for " + customer.getName() + " (Phone: " + customer.getPhoneNumber() + ") at " +
               reservationDateTime + " for " + numberOfGuests + " guests at table " + tableNumber +
               ", Confirmation Code: " + confirmationCode;  // Returns a formatted string with reservation details.
    }
}

class ReservationSystem {  // Defines the ReservationSystem class responsible for managing restaurant reservations.
    private Restaurant restaurant;  // Private instance variable to store the restaurant associated with the system.
    private ArrayList<Reservation> reservations = new ArrayList<>();  // Private list to store all reservations made.
    private Map<Integer, List<LocalDateTime>> availableSlots = new HashMap<>();  // Private map to store available slots for each table.

    public ReservationSystem(Restaurant restaurant) {  // Constructor to initialize the ReservationSystem with a specific restaurant.
        this.restaurant = restaurant;  // Sets the restaurant for the reservation system.
        loadAvailableSlots("available_slots.txt");  // Loads available slots from the specified file into the system.
    }

    // Getter method for the restaurant
    public Restaurant getRestaurant() {  // Returns the restaurant object associated with the system.
        return restaurant;  // Returns the restaurant instance.
    }

    public void loadAvailableSlots(String filename) {  // Loads available slots from a file.
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {  // Creates a BufferedReader to read from the specified file.
            String line;
            while ((line = br.readLine()) != null) {  // Reads the file line by line.
                line = line.trim();  // Trims any leading or trailing whitespace from the line.

                // Skip empty lines
                if (line.isEmpty()) continue;  // Skips empty lines in the file.

                String[] details = line.split(",");  // Splits the line by commas to extract the details.

                // Check if the line has the required number of details
                if (details.length < 3) {  // If the line doesn't contain at least 3 details, it's considered invalid.
                    System.out.println("Skipping invalid line: " + line);  // Prints a message for the invalid line.
                    continue;  // Skips the invalid line.
                }

                try {
                    int tableNumber = Integer.parseInt(details[0].trim());  // Parses the table number from the first element.
                    LocalDate date = LocalDate.parse(details[1].trim());  // Parses the reservation date from the second element.
                    LocalTime time = LocalTime.parse(details[2].trim());  // Parses the reservation time from the third element.
                    LocalDateTime dateTime = LocalDateTime.of(date, time);  // Combines the date and time into a LocalDateTime object.

                    availableSlots.putIfAbsent(tableNumber, new ArrayList<>());  // Adds the table number to the availableSlots map if it's not already present.
                    availableSlots.get(tableNumber).add(dateTime);  // Adds the available slot to the list for the specific table.
                } catch (NumberFormatException | DateTimeParseException e) {  // Catches any parsing errors for numbers or date/time.
                    System.out.println("Error parsing line: " + line + " - " + e.getMessage());  // Prints the error message for the parsing issue.
                }
            }
        } catch (IOException e) {  // Catches any IOExceptions that occur while reading the file.
            System.out.println("Error loading available slots: " + e.getMessage());  // Prints the error message for the IO issue.
        }
    }

    public void loadReservations(String filename) {  // Loads reservations from a file.
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {  // Creates a BufferedReader to read from the specified file.
            String line;
            while ((line = br.readLine()) != null) {  // Reads the file line by line.
                line = line.trim();  // Trims any leading or trailing whitespace from the line.
                if (line.isEmpty()) continue;  // Skips empty lines in the file.

                try {
                    String[] details = line.split(",");  // Splits the line by commas to extract the reservation details.
                    if (details.length >= 6) {  // If the line contains at least 6 details, it's considered valid.
                        String name = details[0].trim();  // Extracts the customer's name.
                        String phone = details[1].trim();  // Extracts the customer's phone number.
                        LocalDate date = LocalDate.parse(details[2].trim());  // Parses the reservation date.
                        LocalTime time = LocalTime.parse(details[3].trim());  // Parses the reservation time.
                        int guests = Integer.parseInt(details[4].trim());  // Parses the number of guests.
                        int tableNumber = Integer.parseInt(details[5].trim());  // Parses the table number.
                        String confirmationCode = details[6].trim();  // Extracts the confirmation code.

                        Customer customer = new Customer(name, phone);  // Creates a new Customer object.
                        Reservation reservation = new Reservation(customer, LocalDateTime.of(date, time), guests, tableNumber);  // Creates a new Reservation object.
                        reservation.setConfirmationCode(confirmationCode);  // Sets the confirmation code for the reservation.
                        reservations.add(reservation);  // Adds the reservation to the list of reservations.

                        availableSlots.get(tableNumber).remove(LocalDateTime.of(date, time));  // Removes the reserved slot from the available slots list.
                    }
                } catch (Exception e) {  // Catches any errors while processing the reservation line.
                    System.out.println("Error processing line: " + line);  // Prints the error message for the reservation line.
                    e.printStackTrace();  // Prints the stack trace for debugging.
                }
            }
        } catch (IOException e) {  // Catches any IOExceptions that occur while reading the file.
            System.out.println("Error loading reservations: " + e.getMessage());  // Prints the error message for the IO issue.
        }
    }

    public String generateConfirmationCode(String customerName, LocalDateTime reservationDateTime) {  // Generates a unique confirmation code for a reservation.
        String lastName = customerName.split(" ")[1];  // Extracts the last name from the customer's name.
        return lastName + reservationDateTime.toLocalDate().toString().replace("-", "") + reservationDateTime.getHour();  // Generates the confirmation code using the last name, reservation date, and hour.
    }

 // Updated addReservation method in ReservationSystem class
    public boolean addReservation(Reservation reservation) {
        int tableNumber = reservation.getTableNumber();
        LocalDateTime dateTime = reservation.getReservationDateTime();

        if (availableSlots.containsKey(tableNumber) && availableSlots.get(tableNumber).contains(dateTime)) {
            reservations.add(reservation);
            availableSlots.get(tableNumber).remove(dateTime);
            return true;
        } else {
            System.out.println("The slot for table " + tableNumber + " at " + dateTime + " is not available.");
            return false; // Slot not available
        }
    }

    public boolean deleteReservation(String confirmationCode) {  // Attempts to delete a reservation by its confirmation code.
        for (Reservation res : reservations) {  // Loops through all reservations.
            if (res.getConfirmationCode().equals(confirmationCode)) {  // If the reservation's confirmation code matches.
                int tableNumber = res.getTableNumber();  // Gets the table number of the reservation.
                availableSlots.get(tableNumber).add(res.getReservationDateTime());  // Adds the reservation slot back to the available slots.
                Collections.sort(availableSlots.get(tableNumber));  // Sorts the available slots after adding the reserved slot back.
                reservations.remove(res);  // Removes the reservation from the list.
                return true;  // Returns true if the reservation was successfully deleted.
            }
        }
        return false;  // Returns false if no matching reservation was found.
    }

    public boolean editReservation(String confirmationCode, LocalDateTime newDateTime, int newTableNumber) {
        for (Reservation res : reservations) {
            if (res.getConfirmationCode().equals(confirmationCode)) {
                int oldTableNumber = res.getTableNumber();
                LocalDateTime oldDateTime = res.getReservationDateTime();

                // Check if the new slot is available and does not overlap with any existing reservation
                if (availableSlots.containsKey(newTableNumber) && availableSlots.get(newTableNumber).contains(newDateTime)) {
                    for (Reservation existingReservation : reservations) {
                        if (existingReservation.getTableNumber() == newTableNumber &&
                            existingReservation.getReservationDateTime().equals(newDateTime) &&
                            !existingReservation.getConfirmationCode().equals(confirmationCode)) {
                            System.out.println("The new date and time for table " + newTableNumber + " is already booked.");
                            return false; // Conflict found, cannot edit
                        }
                    }

                    // Release the old slot and reserve the new slot
                    availableSlots.get(oldTableNumber).add(oldDateTime); // Release old slot
                    Collections.sort(availableSlots.get(oldTableNumber)); // Sort after releasing old slot

                    res.setReservationDateTime(newDateTime);
                    res.setTableNumber(newTableNumber);
                    availableSlots.get(newTableNumber).remove(newDateTime); // Reserve new slot

                    return true; // Successfully edited
                } else {
                    System.out.println("The new date and time for table " + newTableNumber + " is not available.");
                    return false; // Slot not available
                }
            }
        }
        System.out.println("Reservation not found.");
        return false; // Reservation not found
    }


    public List<Reservation> getReservations() {  // Getter method to retrieve the list of all reservations.
        return reservations;  // Returns the list of reservations.
    }

    public List<LocalDateTime> getAvailableSlots(int tableNumber) {  // Getter method to retrieve available slots for a specific table.
        return availableSlots.getOrDefault(tableNumber, new ArrayList<>());  // Returns the available slots for the table, or an empty list if none are available.
    }

    public void saveReservations(String filename) {  // Saves the reservations to a file.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {  // Creates a BufferedWriter to write to the specified file.
            for (Reservation res : reservations) {  // Loops through all reservations.
                bw.write(res.getCustomer().getName() + ",");  // Writes the customer's name to the file.
                bw.write(res.getCustomer().getPhoneNumber() + ",");  // Writes the customer's phone number to the file.
                bw.write(res.getReservationDateTime().toLocalDate() + ",");  // Writes the reservation date to the file.
                bw.write(res.getReservationDateTime().toLocalTime() + ",");  // Writes the reservation time to the file.
                bw.write(res.getNumberOfGuests() + ",");  // Writes the number of guests to the file.
                bw.write(res.getTableNumber() + ",");  // Writes the table number to the file.
                bw.write(res.getConfirmationCode());  // Writes the confirmation code to the file.
                bw.newLine();  // Writes a new line after each reservation entry.
            }
        } catch (IOException e) {  // Catches any IOExceptions while writing to the file.
            System.out.println("Error saving reservations: " + e.getMessage());  // Prints the error message for the IO issue.
        }
    }

    public void saveAvailableSlots(String filename) {  // Saves available slots to a file.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {  // Creates a BufferedWriter to write to the specified file.
            for (Map.Entry<Integer, List<LocalDateTime>> entry : availableSlots.entrySet()) {  // Loops through each table's available slots.
                for (LocalDateTime slot : entry.getValue()) {  // Loops through each available slot for the table.
                    bw.write(entry.getKey() + ",");  // Writes the table number to the file.
                    bw.write(slot.toLocalDate().toString() + ",");  // Writes the date of the slot.
                    bw.write(slot.toLocalTime().toString());  // Writes the time of the slot.
                    bw.newLine();  // Writes a new line after each slot entry.
                }
            }
        } catch (IOException e) {  // Catches any IOExceptions while writing to the file.
            System.out.println("Error saving available slots: " + e.getMessage());  // Prints the error message for the IO issue.
        }
    }
}
