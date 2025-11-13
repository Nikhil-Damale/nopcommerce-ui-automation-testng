package utils;


import java.util.ArrayList;
import java.util.List;

public class RegisteredUsers {

    // Simple list to store registered users (email + password + name)
    public static List<User> users = new ArrayList<>();

    // Add user after successful registration
    public static void addUser(User user) {
        users.add(user);
    }

    // Get the first registered user → used in E2E test for login
    public static User getFirstUser() {
        if (users.size() > 0) {
            return users.get(0);
        }
        return null;
    }

    // User model class
    public static class User {
        public String firstName;
        public String lastName;
        public String email;
        public String password;

        public User(String firstName, String lastName, String email, String password) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.password = password;
        }
    }
}