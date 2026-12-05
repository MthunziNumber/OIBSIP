package reservation;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException, IOException {
        Database.initialize();
        System.out.println("Database is ready.");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Online Reservation System - input practice");

            String passengerName = readRequiredText(scanner, "Passenger name: ");
            String trainNumber = readTrainNumber(scanner);
            LocalDate journeyDate = readJourneyDate(scanner);

            System.out.println("\nInput accepted:");
            System.out.println("Passenger: " + passengerName);
            System.out.println("Train number: " + trainNumber);
            System.out.println("Journey date: " + journeyDate);
        }
    }

    private static String readRequiredText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be blank. Please try again.");
        }
    }

    private static String readTrainNumber(Scanner scanner) {
        while (true) {
            System.out.print("Train number (digits only): ");
            String value = scanner.nextLine().trim();

            if (value.matches("\\d+")) {
                return value;
            }

            System.out.println("Train number must contain digits only. Please try again.");
        }
    }

    private static LocalDate readJourneyDate(Scanner scanner) {
        while (true) {
            System.out.print("Journey date (yyyy-MM-dd): ");
            String value = scanner.nextLine().trim();

            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException exception) {
                System.out.println("Enter a real date in yyyy-MM-dd format, for example 2026-12-31.");
            }
        }
    }
}
