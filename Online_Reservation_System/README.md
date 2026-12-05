# Online Reservation System

A Java desktop application for booking and cancelling train reservations.

## Requirements

- JDK 17 or newer
- Maven
- SQLite database (created automatically by the application)

## Run the current learning checkpoint

From this directory, run:

```bash
mvn compile exec:java -Dexec.mainClass=reservation.Main
```

The first run downloads the SQLite JDBC library and creates
`data/reservations.db` with the `users`, `trains`, and `reservations` tables.
The current console exercise then asks for a passenger name, train number,
and journey date. It rejects blank names, non-numeric train numbers, and
invalid dates. The console input exercise will later be replaced by Swing
form fields.

## Learning notes

- `Main` is the application's entry point.
- `main` is the method Java runs first.
- `System.out.println` writes a line to the terminal.
- `Scanner` reads text entered in the terminal.
- `String.trim()` removes spaces from the beginning and end of entered text.
- `LocalDate.parse()` converts a date string such as `2026-12-31` into a date
  and throws `DateTimeParseException` for invalid dates.
- A `while` loop lets the program ask again until an input is valid.
- JDBC lets Java send SQL commands to a database. SQLite stores this app's data
  in a local file, and `Database.initialize()` creates the tables if missing.
- `users.username` and `trains.train_number` are primary keys. Reservations
  refer to those records with foreign keys; train names can be looked up from
  the train number instead of being duplicated in each reservation.
- `pom.xml` describes the Maven project and the Java language version used to
  compile it.

## Planned milestones

1. Java input and validation practice (complete)
2. SQLite database schema and JDBC connection (complete)
3. Database operations for users, trains, and reservations (next)
4. Swing login, reservation, and cancellation forms
5. Booking confirmation, PNR lookup, and cancellation
6. Validation, testing, and final documentation
