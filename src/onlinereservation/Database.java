
package onlinereservation;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Database {

    // Load database configuration from .env file
    private static final Properties DB_CONFIG = loadConfig();

    private static Properties loadConfig() {
        Properties properties = new Properties();

        try (FileInputStream input = new FileInputStream(".env")) {
            properties.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(
                    "Unable to load .env file: " + e.getMessage()
            );
        }

        return properties;
    }

    // MySQL database connection details
    private static final String URL =
            DB_CONFIG.getProperty("DB_URL");

    private static final String USER =
            DB_CONFIG.getProperty("DB_USER");

    private static final String PASSWORD =
            DB_CONFIG.getProperty("DB_PASSWORD");

    // Establish database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Create tables and insert sample data
    public static void initializeDatabase() {

        String createUsers = """
            CREATE TABLE IF NOT EXISTS users (
                username VARCHAR(50) PRIMARY KEY,
                password VARCHAR(100) NOT NULL
            )
            """;

        String createTrains = """
            CREATE TABLE IF NOT EXISTS trains (
                train_number INT PRIMARY KEY,
                train_name VARCHAR(100) NOT NULL
            )
            """;

        String createReservations = """
            CREATE TABLE IF NOT EXISTS reservations (
                pnr BIGINT AUTO_INCREMENT PRIMARY KEY,
                passenger_name VARCHAR(100) NOT NULL,
                train_number INT NOT NULL,
                train_name VARCHAR(100) NOT NULL,
                class_type VARCHAR(30) NOT NULL,
                journey_date DATE NOT NULL,
                source VARCHAR(100) NOT NULL,
                destination VARCHAR(100) NOT NULL
            )
            """;

        try (Connection con = getConnection();
             Statement stmt = con.createStatement()) {

            stmt.execute(createUsers);
            stmt.execute(createTrains);
            stmt.execute(createReservations);

            // Insert default login account
            String userSQL = """
                INSERT IGNORE INTO users(username, password)
                VALUES (?, ?)
                """;

            try (PreparedStatement ps = con.prepareStatement(userSQL)) {
                ps.setString(1, "admin");
                ps.setString(2, "admin123");
                ps.executeUpdate();
            }

            // Insert sample train details
            addTrain(con, 12621, "Tamil Nadu Express");
            addTrain(con, 12623, "Thirukkural Express");
            addTrain(con, 12631, "Nellai Express");
            addTrain(con, 12633, "Kanyakumari Express");
            addTrain(con, 12635, "Vaigai Express");

            System.out.println("MySQL Database initialized successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Add train details
    private static void addTrain(Connection con, int number, String name)
            throws SQLException {

        String sql = """
            INSERT IGNORE INTO trains(train_number, train_name)
            VALUES (?, ?)
            """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, number);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    // Validate login credentials
    public static boolean validateLogin(String username, String password) {

        String sql = """
            SELECT * FROM users
            WHERE username = ? AND password = ?
            """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get train name using train number
    public static String getTrainName(int trainNumber) {

        String sql =
                "SELECT train_name FROM trains WHERE train_number = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, trainNumber);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("train_name");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Book ticket and generate PNR
    public static long bookTicket(
            String passengerName,
            int trainNumber,
            String trainName,
            String classType,
            String journeyDate,
            String source,
            String destination) {

        String sql = """
            INSERT INTO reservations(
                passenger_name,
                train_number,
                train_name,
                class_type,
                journey_date,
                source,
                destination
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, passengerName);
            ps.setInt(2, trainNumber);
            ps.setString(3, trainName);
            ps.setString(4, classType);
            ps.setDate(5, Date.valueOf(journeyDate));
            ps.setString(6, source);
            ps.setString(7, destination);

            ps.executeUpdate();

            // Retrieve automatically generated PNR
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // Fetch reservation using PNR
    public static String getReservation(long pnr) {

        String sql =
                "SELECT * FROM reservations WHERE pnr = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, pnr);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    return "PNR: PNR" + rs.getLong("pnr")
                            + "\nPassenger Name: "
                            + rs.getString("passenger_name")
                            + "\nTrain Number: "
                            + rs.getInt("train_number")
                            + "\nTrain Name: "
                            + rs.getString("train_name")
                            + "\nClass: "
                            + rs.getString("class_type")
                            + "\nJourney Date: "
                            + rs.getDate("journey_date")
                            + "\nSource: "
                            + rs.getString("source")
                            + "\nDestination: "
                            + rs.getString("destination");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Cancel reservation using PNR
    public static boolean cancelReservation(long pnr) {

        String sql =
                "DELETE FROM reservations WHERE pnr = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, pnr);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
