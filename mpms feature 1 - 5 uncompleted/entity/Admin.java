package entity; // package entity;
/**
 * Represents an administrator user in the system.
 */
public class Admin extends User {

    /**
     * Constructs an Admin with the specified details.
     *
     * @param email         the admin's email address
     * @param password      the admin's password
     * @param firstName     the admin's first name
     * @param lastName      the admin's last name
     * @param mobileNumber  the admin's mobile phone number
     */
    public Admin(String email, String password, String firstName, String lastName, String mobileNumber) {
        super(email, password, firstName, lastName, mobileNumber);
    }
}
