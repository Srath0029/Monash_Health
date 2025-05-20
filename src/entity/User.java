package src.entity;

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

    // Getter methods with Javadoc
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

    // Setter methods from backup
    /**
     * Sets the user's email address.
     * @param email the new email address
     */
    public void setEmail(String email) { this.email = email; }

    /**
     * Sets the user's password.
     * @param password the new password
     */
    public void setPassword(String password) { this.password = password; }

    /**
     * Sets the user's first name.
     * @param firstName the new first name
     */
    public void setFirstName(String firstName) { this.firstName = firstName; }

    /**
     * Sets the user's last name.
     * @param lastName the new last name
     */
    public void setLastName(String lastName) { this.lastName = lastName; }

    /**
     * Sets the user's mobile number.
     * @param mobileNumber the new mobile number
     */
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
}
