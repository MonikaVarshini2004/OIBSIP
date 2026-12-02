package onlineexam;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExamSystem extends JFrame {

    // Screen management
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // User
    private User user;

    // Login components
    private JTextField usernameField;
    private JPasswordField passwordField;

    // Profile components
    private JTextField displayNameField;
    private JPasswordField newPasswordField;

    // Exam components
    private JLabel welcomeLabel;
    private JLabel timerLabel;
    private JLabel questionNumberLabel;
    private JLabel questionLabel;

    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;

    private JButton previousButton;
    private JButton nextButton;

    // Result components
    private JLabel resultLabel;
    private JTextArea resultDetails;

    // Exam data
    private Question[] questions;

    private int[] selectedAnswers;
    private int currentQuestion = 0;

    // Timer settings
    private final int totalTime = 30 * 60;
    private int remainingTime;

    private Timer examTimer;
    private boolean examActive = false;

    // Constructor
    public ExamSystem() {

        setTitle("Online Examination System");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Sample login account
        user = new User("student", "1234", "Student");

        // Load questions
        loadQuestions();

        selectedAnswers = new int[questions.length];

        for (int i = 0; i < selectedAnswers.length; i++) {
            selectedAnswers[i] = -1;
        }

        // CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add screens
        mainPanel.add(createLoginScreen(), "LOGIN");
        mainPanel.add(createProfileScreen(), "PROFILE");
        mainPanel.add(createExamScreen(), "EXAM");
        mainPanel.add(createResultScreen(), "RESULT");

        add(mainPanel);

        // Window close handling
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                if (examActive) {

                    int choice = JOptionPane.showConfirmDialog(
                        ExamSystem.this,
                        "Are you sure you want to quit the examination?",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION
                    );

                    if (choice == JOptionPane.YES_OPTION) {
                        examActive = false;
                        examTimer.stop();
                        dispose();
                    }

                } else {

                    dispose();

                }
            }
        });

    }

    // Load sample MCQ questions

private void loadQuestions() {

    // Create the question bank
    List<Question> questionBank = new ArrayList<>();

    questionBank.add(new Question(
        "Which language is used for Android development?",
        new String[]{"Python", "Java", "C", "PHP"}, 1
    ));

    questionBank.add(new Question(
        "Which keyword is used to inherit a class in Java?",
        new String[]{"implements", "extends", "inherits", "super"}, 1
    ));

    questionBank.add(new Question(
        "Which collection allows duplicate elements?",
        new String[]{"Set", "Map", "List", "None"}, 2
    ));

    questionBank.add(new Question(
        "Which method is the entry point of a Java application?",
        new String[]{"start()", "run()", "main()", "init()"}, 2
    ));

    questionBank.add(new Question(
        "Which keyword is used to create an object?",
        new String[]{"class", "new", "this", "static"}, 1
    ));

    questionBank.add(new Question(
        "Which package contains JFrame?",
        new String[]{"java.io", "java.util", "javax.swing", "java.sql"}, 2
    ));

    questionBank.add(new Question(
        "Which data type stores true or false?",
        new String[]{"int", "char", "boolean", "double"}, 2
    ));

    questionBank.add(new Question(
        "Which keyword prevents method overriding?",
        new String[]{"static", "final", "private", "abstract"}, 1
    ));

    questionBank.add(new Question(
        "Which operator compares two values for equality?",
        new String[]{"=", "==", "!=", "&&"}, 1
    ));

    questionBank.add(new Question(
        "Which class generates random numbers?",
        new String[]{"Scanner", "Random", "String", "System"}, 1
    ));

    questionBank.add(new Question(
        "Which keyword is used to implement an interface?",
        new String[]{"extends", "implements", "interface", "super"}, 1
    ));

    questionBank.add(new Question(
        "Which loop executes at least once?",
        new String[]{"for", "while", "do-while", "foreach"}, 2
    ));

    questionBank.add(new Question(
        "Which keyword refers to the current object?",
        new String[]{"super", "this", "static", "final"}, 1
    ));

    questionBank.add(new Question(
        "Which collection stores key-value pairs?",
        new String[]{"ArrayList", "HashSet", "HashMap", "LinkedList"}, 2
    ));

    questionBank.add(new Question(
        "Which exception occurs when dividing an integer by zero?",
        new String[]{"IOException", "ArithmeticException",
                      "NullPointerException", "ClassNotFoundException"}, 1
    ));

    questionBank.add(new Question(
        "Which method compares two strings by content?",
        new String[]{"==", "compare", "equals()", "toString()"}, 2
    ));

    questionBank.add(new Question(
        "Which access modifier allows access from anywhere?",
        new String[]{"private", "protected", "default", "public"}, 3
    ));

    questionBank.add(new Question(
        "Which keyword is used to handle exceptions?",
        new String[]{"try", "throw", "catch", "All of these"}, 3
    ));

    questionBank.add(new Question(
        "Which class is used to take console input?",
        new String[]{"Printer", "Scanner", "Writer", "File"}, 1
    ));

    questionBank.add(new Question(
        "Which keyword is used to define a constant-like variable?",
        new String[]{"static", "final", "constant", "fixed"}, 1
    ));

    // Shuffle all 20 questions
    Collections.shuffle(questionBank);

    // Select only the first 10 questions
    questions = questionBank.subList(0, 10)
            .toArray(new Question[0]);
}


    // ================= LOGIN SCREEN =================

    private JPanel createLoginScreen() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 245, 255));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel(
            "ONLINE EXAMINATION SYSTEM",
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        usernameField = new JTextField(18);
        passwordField = new JPasswordField(18);

        JButton loginButton = new JButton("Login");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridy = 1;
        panel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(loginButton, gbc);

        loginButton.addActionListener(e -> login());

        passwordField.addActionListener(e -> login());

        return panel;
    }

    // Login validation
    private void login() {

        String username = usernameField.getText().trim();

        String password = new String(
            passwordField.getPassword()
        );

        if (user.validateLogin(username, password)) {

            displayNameField.setText(user.getDisplayName());

            newPasswordField.setText("");

            cardLayout.show(mainPanel, "PROFILE");

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password!",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );

        }
    }

    // ================= PROFILE SCREEN =================


private JPanel createProfileScreen() {

    JPanel panel = new JPanel(new GridBagLayout());

    panel.setBackground(new Color(240, 245, 255));

    GridBagConstraints gbc = new GridBagConstraints();

    gbc.insets = new Insets(12, 12, 12, 12);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    JLabel title = new JLabel(
        "UPDATE YOUR PROFILE",
        JLabel.CENTER
    );

    title.setFont(new Font("Arial", Font.BOLD, 24));

    displayNameField = new JTextField(18);
    newPasswordField = new JPasswordField(18);

    JButton saveButton = new JButton("Save Profile");
    JButton startButton = new JButton("Start Examination");

    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2;

    panel.add(title, gbc);

    gbc.gridwidth = 1;

    gbc.gridx = 0;
    gbc.gridy = 1;
    panel.add(new JLabel("Display Name:"), gbc);

    gbc.gridx = 1;
    panel.add(displayNameField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 2;
    panel.add(new JLabel("New Password:"), gbc);

    gbc.gridx = 1;
    panel.add(newPasswordField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 3;
    panel.add(saveButton, gbc);

    gbc.gridx = 1;
    panel.add(startButton, gbc);

    // Save profile separately
    saveButton.addActionListener(e -> saveProfileDetails());

    // Save profile and start exam
    startButton.addActionListener(e -> {

        if (saveProfileDetails()) {
            startExam();
        }

    });

    return panel;
}

// Save profile details
private boolean saveProfileDetails() {

    String displayName = displayNameField.getText().trim();

    String newPassword = new String(
        newPasswordField.getPassword()
    );

    if (displayName.isEmpty()) {

        JOptionPane.showMessageDialog(
            this,
            "Display name cannot be empty!"
        );

        return false;
    }

    boolean saved = user.updateProfile(displayName, newPassword);

    if (saved) {

        newPasswordField.setText("");

        JOptionPane.showMessageDialog(
            this,
            "Profile updated successfully!"
        );

        return true;

    } else {

        JOptionPane.showMessageDialog(
            this,
            "Unable to save profile. Please try again.",
            "Save Error",
            JOptionPane.ERROR_MESSAGE
        );

        return false;
    }
}

    // ================= EXAM SCREEN =================

    private JPanel createExamScreen() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // Top section
        JPanel topPanel = new JPanel(new BorderLayout());

        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));

        timerLabel = new JLabel("30:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        timerLabel.setForeground(Color.RED);

        topPanel.add(welcomeLabel, BorderLayout.WEST);
        topPanel.add(timerLabel, BorderLayout.EAST);

        panel.add(topPanel, BorderLayout.NORTH);

        // Center question section
        JPanel centerPanel = new JPanel(new BorderLayout(10, 15));

        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        questionLabel = new JLabel();
        questionLabel.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 10));

        headingPanel.add(questionNumberLabel);
        headingPanel.add(questionLabel);

        centerPanel.add(headingPanel, BorderLayout.NORTH);

        // Radio button options
        JPanel optionsPanel = new JPanel(
            new GridLayout(4, 1, 10, 10)
        );

        optionButtons = new JRadioButton[4];

        optionGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {

            optionButtons[i] = new JRadioButton();

            optionButtons[i].setFont(
                new Font("Arial", Font.PLAIN, 16)
            );

            optionGroup.add(optionButtons[i]);

            optionsPanel.add(optionButtons[i]);

            final int answerIndex = i;

            optionButtons[i].addActionListener(e -> {

                selectedAnswers[currentQuestion] = answerIndex;

            });
        }

        centerPanel.add(optionsPanel, BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);

        // Bottom navigation
        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 20, 10)
        );

        previousButton = new JButton("Previous");
        nextButton = new JButton("Next");

        JButton submitButton = new JButton("Submit Exam");

        bottomPanel.add(previousButton);
        bottomPanel.add(nextButton);
        bottomPanel.add(submitButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        previousButton.addActionListener(e -> {

            if (currentQuestion > 0) {

                currentQuestion--;

                displayQuestion();

            }

        });

        nextButton.addActionListener(e -> {

            if (currentQuestion < questions.length - 1) {

                currentQuestion++;

                displayQuestion();

            }

        });

        submitButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to submit your examination?",
                "Confirm Submission",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                submitExam(false);

            }

        });

        return panel;
    }

    // Start examination

private void startExam() {

    // Select a fresh random set of 10 questions
    loadQuestions();

    // Reset answers for the new question set
    selectedAnswers = new int[questions.length];

    for (int i = 0; i < selectedAnswers.length; i++) {
        selectedAnswers[i] = -1;
    }

    currentQuestion = 0;

    remainingTime = totalTime;

    examActive = true;

    welcomeLabel.setText(
        "Welcome, " + user.getDisplayName()
    );

    displayQuestion();

    updateTimerLabel();

    cardLayout.show(mainPanel, "EXAM");

    examTimer = new Timer(1000, e -> {

        remainingTime--;

        updateTimerLabel();

        if (remainingTime <= 0) {

            examTimer.stop();

            JOptionPane.showMessageDialog(
                this,
                "Time is over! Your exam will be submitted automatically."
            );

            submitExam(true);
        }
    });

    examTimer.start();
}


    // Display current question
    private void displayQuestion() {

        Question question = questions[currentQuestion];

        questionNumberLabel.setText(
            "Question " + (currentQuestion + 1)
            + " of " + questions.length
        );

        questionLabel.setText(
            "<html>" + question.getQuestionText() + "</html>"
        );

        String[] options = question.getOptions();

        optionGroup.clearSelection();

        for (int i = 0; i < 4; i++) {

            optionButtons[i].setText(
                (char) ('A' + i) + ". " + options[i]
            );

            optionButtons[i].setSelected(
                selectedAnswers[currentQuestion] == i
            );
        }

        previousButton.setEnabled(currentQuestion > 0);

        nextButton.setEnabled(
            currentQuestion < questions.length - 1
        );
    }

    // Update countdown display
    private void updateTimerLabel() {

        int minutes = remainingTime / 60;

        int seconds = remainingTime % 60;

        timerLabel.setText(
            String.format("Time Remaining: %02d:%02d",
                minutes, seconds)
        );
    }

    // ================= SUBMIT EXAM =================

    private void submitExam(boolean automatic) {

        if (!examActive) {
            return;
        }

        examActive = false;

        examTimer.stop();

        int correct = 0;
        int incorrect = 0;
        int unanswered = 0;

        StringBuilder details = new StringBuilder();

        details.append("EXAMINATION RESULT\n\n");

        for (int i = 0; i < questions.length; i++) {

            Question question = questions[i];

            int selected = selectedAnswers[i];

            int answer = question.getCorrectAnswer();

            details.append("Question ")
                .append(i + 1).append(": ")
                .append(question.getQuestionText()).append("\n");

            if (selected == answer) {

                correct++;

                details.append("Your answer: ")
                    .append(question.getOptions()[selected])
                    .append(" - CORRECT\n");

            } else if (selected == -1) {

                unanswered++;

                details.append("Your answer: Not Answered\n");

                details.append("Correct answer: ")
                    .append(question.getOptions()[answer])
                    .append("\n");

            } else {

                incorrect++;

                details.append("Your answer: ")
                    .append(question.getOptions()[selected])
                    .append(" - INCORRECT\n");

                details.append("Correct answer: ")
                    .append(question.getOptions()[answer])
                    .append("\n");

            }

            details.append("--------------------------------\n");
        }

        int timeTaken = totalTime - remainingTime;

        int minutes = timeTaken / 60;
        int seconds = timeTaken % 60;

        resultLabel.setText(
            "Your Score: " + correct + " / " + questions.length
            + "     |     Correct: " + correct
            + "     |     Incorrect: " + incorrect
            + "     |     Unanswered: " + unanswered
        );

        resultDetails.setText(
            "Submission: " + (automatic ? "Automatic" : "Manual")
            + "\nTime Taken: "
            + String.format("%02d:%02d", minutes, seconds)
            + "\n\n" + details
        );

        cardLayout.show(mainPanel, "RESULT");
    }

    // ================= RESULT SCREEN =================

    private JPanel createResultScreen() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel(
            "EXAMINATION RESULT",
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        resultLabel = new JLabel(
            "Your Score",
            JLabel.CENTER
        );

        resultLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        resultDetails = new JTextArea();

        resultDetails.setEditable(false);

        resultDetails.setFont(
            new Font("Monospaced", Font.PLAIN, 13)
        );

        resultDetails.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(resultDetails);

        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(e -> logout());

        panel.add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(resultLabel, BorderLayout.NORTH);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        bottomPanel.add(logoutButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // Logout
    private void logout() {

        if (examTimer != null && examTimer.isRunning()) {
            examTimer.stop();
        }

        examActive = false;

        usernameField.setText("");
        passwordField.setText("");

        cardLayout.show(mainPanel, "LOGIN");
    }
}
