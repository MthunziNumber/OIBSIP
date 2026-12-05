# Online Reservation System

A Java desktop application for booking and cancelling train reservations.

## Requirements

- JDK 17 or newer
- Maven

## Run the current learning checkpoint

From this directory, run:

```bash
mvn compile
java -cp target/classes reservation.Main
```

The current console exercise asks for a passenger name, train number, and
journey date. It rejects blank names, non-numeric train numbers, and invalid
dates. This console code is for learning input validation; it will later be
replaced by Swing form fields.

## Learning notes

- `Main` is the application's entry point.
- `main` is the method Java runs first.
- `System.out.println` writes a line to the terminal.
- `Scanner` reads text entered in the terminal.
- `String.trim()` removes spaces from the beginning and end of entered text.
- `LocalDate.parse()` converts a date string such as `2026-12-31` into a date
  and throws `DateTimeParseException` for invalid dates.
- A `while` loop lets the program ask again until an input is valid.
- `pom.xml` describes the Maven project and the Java language version used to
  compile it.

## Planned milestones

1. Java input and validation practice
2. SQLite database schema and JDBC connection
3. Database operations for users, trains, and reservations
4. Swing login, reservation, and cancellation forms
5. Booking confirmation, PNR lookup, and cancellation
6. Validation, testing, and final documentation
