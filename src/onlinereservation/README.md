# Online Reservation System – Java Swing Application

**Internship:** Oasis Infobyte Internship Program  
**Task:** Task 1 – Online Reservation System  
**Programming Language:** Java  
**Application Type:** Desktop GUI Application  
**GUI Framework:** Java Swing  
**Database:** MySQL  
**Database Connectivity:** JDBC  
**IDE:** Eclipse

---

## 1. Project Overview

The Online Reservation System is a Java-based desktop application developed using Java Swing and MySQL.

The application allows users to log in, book train tickets, retrieve reservation details using a PNR number, and cancel existing reservations.

It uses JDBC to connect the Java application with a MySQL database for storing and managing user accounts, train details, and reservation records.

## 2. Features

- **Login System:** Authenticates users using a username and password.
- **Train Reservation:** Allows users to enter passenger and journey details.
- **Train Details:** Fetches the train name using the train number.
- **Class Selection:** Allows users to select a travel class.
- **PNR Generation:** Generates a unique PNR for every successful booking.
- **Booking Confirmation:** Displays reservation details after successful booking.
- **Ticket Cancellation:** Retrieves booking details using the PNR number.
- **Cancellation Confirmation:** Asks for confirmation before cancelling a ticket.
- **Input Validation:** Checks required fields and validates user input.
- **Database Integration:** Stores and retrieves reservation information using MySQL and JDBC.

## 3. Technologies Used

- Java (JDK 21)
- Java Swing
- Java AWT
- MySQL
- JDBC
- MySQL Connector/J
- Eclipse IDE
- Git and GitHub

## 4. Project Structure

```text
onlinereservation/
│
├── Database.java
├── LoginFrame.java
├── Main.java
└── ReservationFrame.java
```

## 5. Database Setup – MySQL

The application uses MySQL to store user credentials, train details, and reservation records.

### Step 1: Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE IF NOT EXISTS reservation_db;

USE reservation_db;
```

### Step 2: Create the Users Table

```sql
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL
);
```

### Step 3: Insert Default Login Credentials

```sql
INSERT INTO users (username, password)
VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password = 'admin123';
```

**Default Login Credentials:**

| Username | Password |
|---|---|
| admin | admin123 |

### Step 4: Create the Trains Table

```sql
CREATE TABLE IF NOT EXISTS trains (
    train_number INT PRIMARY KEY,
    train_name VARCHAR(100) NOT NULL
);
```

### Step 5: Insert Sample Train Details

```sql
INSERT IGNORE INTO trains (train_number, train_name)
VALUES
(12621, 'Tamil Nadu Express'),
(12623, 'Thirukkural Express'),
(12631, 'Nellai Express'),
(12633, 'Kanyakumari Express'),
(12635, 'Vaigai Express');
```

### Step 6: Create the Reservations Table

```sql
CREATE TABLE IF NOT EXISTS reservations (
    pnr BIGINT PRIMARY KEY AUTO_INCREMENT,
    passenger_name VARCHAR(100) NOT NULL,
    train_number INT NOT NULL,
    train_name VARCHAR(100) NOT NULL,
    class_type VARCHAR(50) NOT NULL,
    journey_date DATE NOT NULL,
    source VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL
);
```

### Step 7: Verify Database Tables

Execute the following commands to verify the database setup:

```sql
SHOW TABLES;

SELECT * FROM users;

SELECT * FROM trains;

SELECT * FROM reservations;
```

## 6. MySQL JDBC Configuration

Configure the MySQL connection details in `Database.java`.

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/reservation_db";

private static final String USER = "root";

private static final String PASSWORD = "your_mysql_password";
```

Replace `your_mysql_password` with your local MySQL password.

**MySQL Connector/J Setup:**

1. Download MySQL Connector/J.
2. Open the Eclipse project.
3. Right-click the project and select **Build Path → Configure Build Path**.
4. Open the **Libraries** tab.
5. Select **Add External JARs**.
6. Choose the MySQL Connector/J JAR file.
7. Click **Apply and Close**.

## 7. Default Login Credentials

Use the following credentials to access the application:

| Field | Value |
|---|---|
| Username | admin |
| Password | admin123 |

These are the default demonstration credentials inserted into the MySQL database.

## 8. How to Run the Project

### Prerequisites

- Java Development Kit (JDK 21 or compatible version)
- Eclipse IDE
- MySQL Server
- MySQL Workbench
- MySQL Connector/J

### Execution Steps

1. Clone or download this GitHub repository.
2. Open Eclipse IDE.
3. Import the `OIBSIP` project.
4. Start the MySQL server.
5. Open MySQL Workbench.
6. Execute the database creation and table setup commands provided above.
7. Configure the database connection details in `Database.java`.
8. Add MySQL Connector/J to the project's build path.
9. Open `Main.java`.
10. Right-click and select **Run As → Java Application**.
11. The login screen will appear.
12. Enter the default login credentials to access the reservation system.

## 9. How to Use the Application

### A. Login

1. Launch the application.
2. Enter a valid username.
3. Enter the corresponding password.
4. Click the Login button.
5. On successful authentication, the reservation interface will open.

### B. Book Ticket

1. Open the **Book Ticket** tab.
2. Enter the passenger name.
3. Enter the train number.
4. Click **Fetch Train** to retrieve the corresponding train name.
5. Select the class type.
6. Enter the journey date in `yyyy-MM-dd` format.
7. Enter the source station.
8. Enter the destination station.
9. Click **Book Ticket**.
10. A confirmation dialog displays the booking details and generated PNR number.

### C. Cancel Ticket

1. Open the **Cancel Ticket** tab.
2. Enter the PNR number.
3. Click the Fetch button to retrieve reservation details.
4. Verify the displayed booking information.
5. Click the Cancel Ticket button.
6. Confirm the cancellation when prompted.
7. The reservation is removed from the database after successful cancellation.

## 10. Concepts Implemented

| Concept | Description |
|---|---|
| JFrame | Creates application windows |
| JPanel | Organizes GUI components |
| JLabel | Displays labels and information |
| JTextField | Accepts user input |
| JButton | Handles user actions |
| JComboBox | Provides class selection |
| ActionListener | Handles button events |
| JDBC | Connects Java with MySQL |
| PreparedStatement | Executes parameterized SQL queries |
| ResultSet | Retrieves database records |
| SQL INSERT | Stores reservation details |
| SQL SELECT | Retrieves database records |
| SQL DELETE | Removes cancelled reservations |
| AUTO_INCREMENT | Generates unique PNR values |
| Exception Handling | Handles database and input errors |
| Input Validation | Checks user-entered information |

## 11. Limitations

- The application uses a local MySQL database.
- It does not include online payment integration.
- It does not connect to a live railway reservation service.
- Train details are based on the sample records configured in the database.
- The application is designed as a basic desktop reservation system.

## 12. Future Enhancements

- Add an administrator dashboard.
- Add user registration and password management.
- Integrate online payment functionality.
- Add ticket printing and PDF generation.
- Add seat availability management.
- Add more train details and routes.
- Improve the graphical interface with custom themes.

## 13. Conclusion

The Online Reservation System demonstrates Java Swing GUI development, MySQL database integration, and JDBC operations.

It provides practical experience in developing a desktop application with login authentication, train details retrieval, ticket booking, PNR generation, and ticket cancellation.

---

**Developed as part of the Oasis Infobyte Internship Program – Task 1.**