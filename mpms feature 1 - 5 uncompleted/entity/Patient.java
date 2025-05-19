package entity; // package entity;

/**
 * Represents a patient user with additional personal details.
 */
public class Patient extends User {
    private String dob;      // Date of birth
    private String gender;   // Gender of the patient
    private String address;  // Residential address

    /**
     * Constructs a Patient instance with user details and patient-specific information.
     *
     * @param email        the patient's email address
     * @param password     the patient's password
     * @param firstName    the patient's first name
     * @param lastName     the patient's last name
     * @param mobileNumber the patient's mobile phone number
     * @param dob          the patient's date of birth
     * @param gender       the patient's gender
     * @param address      the patient's residential address
     */
    public Patient(String email, String password, String firstName, String lastName,
                   String mobileNumber, String dob, String gender, String address) {
        super(email, password, firstName, lastName, mobileNumber);
        this.dob = dob;
        this.gender = gender;
        this.address = address;
    }

    /**
     * Gets the patient's date of birth.
     *
     * @return date of birth as a String
     */
    public String getDob() {
        return dob;
    }

    /**
     * Gets the patient's gender.
     *
     * @return gender as a String
     */
    public String getGender() {
        return gender;
    }

    /**
     * Gets the patient's residential address.
     *
     * @return address as a String
     */
    public String getAddress() {
        return address;
    }
}
