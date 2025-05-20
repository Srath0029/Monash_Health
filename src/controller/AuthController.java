package src.controller; 

import java.util.HashMap;

/**
 * AuthController handles user authentication and manages a list of registered users.
 */
public class AuthController {
    private HashMap<String, src.entity.User> users = new HashMap<>();

    /**
     * Constructs an AuthController and initializes some default users.
     * Adds one admin and two patients to the user list.
     */
    public AuthController() {
        users.put(Constants.ADMIN_EMAIL, new Admin(Constants.ADMIN_EMAIL, Constants.ADMIN_PASSWORD, "System", "Admin", "0411222333"));
        users.put("patient1@student.monash.edu", new Patient("patient1@student.monash.edu", "Monash1234!", "John", "Doe", "0400000000", "01/01/2000", "Male", ""));
        users.put("patient2@student.monash.edu", new Patient("patient2@student.monash.edu", "Monash1234!", "Jane", "Smith", "0400000001", "02/02/2001", "Female", ""));
    }

    /**
     * Authenticates a user based on email and password.
     *
     * @param email    the user's email address
     * @param password the user's password
     * @return the User object if authentication is successful, otherwise null
     */
    public User login(String email, String password) {
        if (users.containsKey(email) && users.get(email).getPassword().equals(password)) {
            return users.get(email);
        }
        return null;
    }
}
