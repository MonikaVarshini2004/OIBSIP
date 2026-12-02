# Online Examination System – Java Swing Application

**Internship:** Oasis Infobyte Internship Program  
**Task:** Task 4 – Online Examination System  
**Programming Language:** Java  
**Application Type:** Desktop GUI Application  
**GUI Framework:** Java Swing  
**IDE:** Eclipse  
**JDK Version:** Java 21

---

## 1. Project Overview

The Online Examination System is a Java-based desktop application developed using Java Swing.

The application allows students to log in, update their profile information, and attend a multiple-choice examination within a specified time limit.

It provides a user-friendly interface with question navigation, randomized questions, a countdown timer, automatic exam submission, and a result summary.

The application also supports session management and profile updates, providing a simple examination experience for students.

## 2. Features

- **Login System:** Allows students to log in using their username and password.
- **Profile Update:** Allows students to update their display name and password before starting the examination.
- **Multiple Choice Questions:** Displays one question at a time with four answer options.
- **Question Randomization:** Selects 10 questions from a collection of 20 questions in a different order for each examination.
- **Question Navigation:** Provides Next and Previous buttons to navigate between questions.
- **Countdown Timer:** Displays the remaining examination time.
- **Automatic Submission:** Automatically submits the examination when the timer reaches zero.
- **Manual Submission:** Allows students to submit the examination with a confirmation dialog.
- **Result Summary:** Displays the final score and examination results.
- **Answer Evaluation:** Identifies correct and incorrect answers.
- **Session Management:** Displays a confirmation dialog when the user attempts to close the application during an examination.
- **Logout:** Allows students to return to the login screen after viewing their results.
- **Credential Persistence:** Saves updated login credentials using a local properties file, allowing changes to remain available after restarting the application.

## 3. Technologies Used

- Java (JDK 21)
- Java Swing
- Java AWT
- Java Collections Framework
- Java Timer
- CardLayout
- ButtonGroup
- JRadioButton
- Event Handling
- Exception Handling
- Properties File Handling
- Eclipse IDE
- Git and GitHub

## 4. Project Structure

```text
OIBSIP/
│
├── src/
│   │
│   └── onlineexam/
│       ├── Main.java
│       ├── ExamSystem.java
│       ├── Question.java
│       ├── User.java
│       └── README.md
│
└── user.properties
```

**File Descriptions:**

| File | Description |
|---|---|
| Main.java | Entry point of the application |
| ExamSystem.java | Handles the graphical interface and examination workflow |
| Question.java | Represents examination questions and answer options |
| User.java | Handles user credentials, login validation, and profile updates |
| user.properties | Stores user credentials and profile information locally |

### User Profile Configuration

The application uses a local `user.properties` file to store student profile information and login credentials.

The file contains the following properties:

```properties
displayName=Student-moni
password=123
username=student
```

**Property Descriptions:**

- `username`: Stores the student's login username.
- `password`: Stores the student's login password.
- `displayName`: Stores the name displayed in the student profile.

**Important Notes:**

- The `user.properties` file is maintained locally by the application and may be created or updated when the application runs.
- Changes made to the username, password, or display name are saved and remain available after restarting the application.
- The file is located in the project working directory, outside the `src/onlineexam` package.
- This file contains login credentials and must not be uploaded to GitHub.
- A fresh setup may need to create or initialize this file according to the application's login configuration.

## 5. Examination Configuration

The application contains a collection of 20 multiple-choice questions.

| Configuration | Details |
|---|---|
| Total Available Questions | 20 |
| Questions Per Examination | 10 |
| Options Per Question | 4 |
| Question Selection | Randomized |
| Question Order | Shuffled |
| Examination Duration | 30 minutes (if configured) |
| Submission | Manual and Automatic |

Each examination selects 10 questions from the available question collection, helping provide a different question sequence across examination sessions.

## 6. How to Run the Project

### Prerequisites

- Java Development Kit (JDK 21 or compatible version)
- Eclipse IDE

### Execution Steps

1. Clone or download this GitHub repository.
2. Open Eclipse IDE.
3. Import the `OIBSIP` project.
4. Locate the `onlineexam` package under the `src` folder.
5. Ensure that the required Java files are available.
6. Open `Main.java`.
7. Right-click and select **Run As → Java Application**.
8. The login screen will appear.
9. Enter the configured login credentials to access the examination system.

**Note:** The application uses `user.properties` for locally saved profile and login information. Make sure the file is available in the application's working directory and initialized with the required login details.

## 7. How to Use the Application

### A. Login

1. Launch the application.
2. Enter your username.
3. Enter your password.
4. Click the Login button.
5. On successful authentication, the profile update screen appears.

### B. Update Profile

1. Enter your preferred display name.
2. Enter a new password.
3. Click **Start Examination**.
4. The updated profile information and password are saved locally in `user.properties`.

### C. Attend Examination

1. Start the examination after updating your profile.
2. Read the displayed question.
3. Select one of the four available options.
4. Use the Next button to move to the following question.
5. Use the Previous button to revisit earlier questions.
6. Monitor the countdown timer.
7. Click Submit when you have completed the examination.

### D. Examination Submission

The examination can be submitted in two ways:

- **Manual Submission:** The student clicks the Submit button and confirms the submission.
- **Automatic Submission:** The application automatically submits the examination when the countdown timer reaches zero.

### E. View Results

After submission, the result screen displays:

- Total score
- Number of correct answers
- Number of incorrect answers
- Time taken to complete the examination
- Answer evaluation details

### F. Logout

1. Open the result screen.
2. Click the Logout button.
3. The application returns to the login screen.

## 8. Concepts Implemented

| Java Concept / Component | Description |
|---|---|
| JFrame | Creates application windows |
| JPanel | Organizes GUI components |
| JLabel | Displays questions, instructions, and results |
| JTextField | Accepts username and display name |
| JPasswordField | Accepts password input |
| JButton | Handles user actions |
| JRadioButton | Provides multiple-choice options |
| ButtonGroup | Allows only one option to be selected |
| CardLayout | Switches between application screens |
| Timer | Manages the examination countdown |
| ArrayList | Stores examination questions |
| Collections.shuffle() | Randomizes question order |
| ActionListener | Handles button events |
| Properties | Stores user credentials locally |
| Exception Handling | Handles invalid input and application errors |
| Conditional Statements | Evaluates examination answers |

## 9. Limitations

- The application is designed for a single student account.
- User credentials are stored locally rather than in a centralized database.
- Examination questions are predefined in the application.
- The application does not include an online examination server.
- Results are not permanently stored in a database.
- The examination is designed for a desktop environment.

## 10. Future Enhancements

- Add an administrator dashboard.
- Allow administrators to add, update, and delete questions.
- Integrate MySQL for user and examination data management.
- Store examination results permanently.
- Add multiple student accounts.
- Generate downloadable examination reports.
- Add different examination categories and difficulty levels.
- Improve the graphical interface with additional themes.

## 11. Conclusion

The Online Examination System demonstrates Java Swing GUI development, event handling, question management, randomized question selection, timer functionality, and result evaluation.

It provides practical experience in developing a desktop-based examination application with login authentication, profile management, multiple-choice questions, automatic submission, and result generation.

---

**Developed as part of the Oasis Infobyte Internship Program – Task 4.**