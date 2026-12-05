package reservation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final Path DATABASE_PATH = Path.of("data", "reservations.db");

    private Database() {
    }

    public static Connection connect() throws SQLException, IOException {
        Files.createDirectories(DATABASE_PATH.getParent());
        Connection connection = DriverManager.getConnection(
                "jdbc:sqlite:" + DATABASE_PATH.toAbsolutePath());

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
            return connection;
        } catch (SQLException exception) {
            try {
                connection.close();
            } catch (SQLException closeException) {
                exception.addSuppressed(closeException);
            }
            throw exception;
        }
    }

    public static void initialize() throws SQLException, IOException {
        String[] createTables = {
                """
                CREATE TABLE IF NOT EXISTS users (
                    username TEXT PRIMARY KEY,
                    password_hash TEXT NOT NULL
                )
                """,
                """
                CREATE TABLE IF NOT EXISTS trains (
                    train_number TEXT PRIMARY KEY,
                    train_name TEXT NOT NULL
                )
                """,
                """
                CREATE TABLE IF NOT EXISTS reservations (
                    pnr TEXT PRIMARY KEY,
                    username TEXT NOT NULL,
                    passenger_name TEXT NOT NULL,
                    train_number TEXT NOT NULL,
                    class_type TEXT NOT NULL,
                    journey_date TEXT NOT NULL,
                    source_station TEXT NOT NULL,
                    destination_station TEXT NOT NULL,
                    booked_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (username) REFERENCES users (username),
                    FOREIGN KEY (train_number) REFERENCES trains (train_number),
                    CHECK (source_station <> destination_station)
                )
                """
        };

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {
            for (String createTable : createTables) {
                statement.execute(createTable);
            }
        }
    }
}
