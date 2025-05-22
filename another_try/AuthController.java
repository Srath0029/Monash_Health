

import java.util.HashMap;

/**
 * AuthController handles user authentication and manages a list of registered users.
 */
public class AuthController {
    private HashMap<String, User> users = new HashMap<>();

    /**
     * Constructs an AuthController and initializes some default users.
     * Adds one admin and two patients to the user list.
     */
    public AuthController() {
        users.put(Constants.ADMIN_EMAIL, new Admin(Constants.ADMIN_EMAIL, Constants.ADMIN_PASSWORD, "System", "Admin", "0411222333"));
        users.put("patient1@student.monash.edu", new Patient(
            "PT-001", // ID
            "John Doe", // name
            "patient1@student.monash.edu", // email
            "Monash1234!", // password
            "0400000000", // phone
            "123 Street", // address
            "MED123456", // medicareNumber
            "12/2025" // medicareExpiry
        ));

        users.put("patient2@student.monash.edu", new Patient(
            "PT-002",
            "Jane Smith",
            "patient2@student.monash.edu",
            "Monash1234!",
            "0400000001",
            "456 Avenue",
            "MED654321",
            "06/2026"
        ));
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
