package onlineexam;


public class User {

    private String username;
    private String password;
    private String displayName;

    // Constructor
    public User(String username, String password, String displayName) {

        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getDisplayName() {
        return displayName;
    }

    // Validate login
    public boolean validateLogin(String enteredUsername, String enteredPassword) {

        return username.equals(enteredUsername)
                && password.equals(enteredPassword);
    }

    // Update profile
    public boolean updateProfile(String newDisplayName, String newPassword) {

        if (newDisplayName == null || newDisplayName.trim().isEmpty()) {
            return false;
        }

        displayName = newDisplayName.trim();

        if (newPassword != null && !newPassword.trim().isEmpty()) {
            password = newPassword;
        }

        return true;
    }
}
