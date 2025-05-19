package entity; // package entity;

/**
 * Abstract base class representing a general user with common attributes.
 */
public abstract class User {
    protected String email;
    protected String password;
    protected String firstName;
    protected String lastName;
    protected String mobileNumber;

    /**
     * Constructs a User with the specified details.
     *
     * @param email         the user's email address
     * @param password      the user's password
     * @param firstName     the user's first name
     * @param lastName      the user's last name
     * @param mobileNumber  the user's mobile phone number
     */
    public User(String email, String password, String firstName, String lastName, String mobileNumber) {
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mobileNumber = mobileNumber;
    }

    /**
     * Gets the user's email address.
     * @return the email address
     */
    public String getEmail() { return email; }

    /**
     * Gets the user's password.
     * @return the password
     */
    public String getPassword() { return password; }

    /**
     * Gets the user's first name.
     * @return the first name
     */
    public String getFirstName() { return firstName; }

    /**
     * Gets the user's last name.
     * @return the last name
     */
    public String getLastName() { return lastName; }

    /**
     * Gets the user's mobile phone number.
     * @return the mobile number
     */
    public String getMobileNumber() { return mobileNumber; }
}
