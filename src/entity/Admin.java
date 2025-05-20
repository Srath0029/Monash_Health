package src.entity;

/**
 * Represents system administrator with extended privileges
 * 
 * <mcsymbol name="Admin" filename="Admin.java" path="mpms feature 1 - 5 uncompleted/entity/Admin.java" startline="3" type="class"></mcsymbol>
 */
public class Admin extends User {
    /**
     * Full-parameter constructor with validation
     * 
     * @param email        must follow RFC5322 standard
     * @param password     minimum 8 characters with mixed case
     * @param firstName    alphabetic characters only
     * @param lastName     alphabetic characters only
     * @param mobileNumber Australian format (04XX XXX XXX)
     */
    public Admin(String email, String password, 
                String firstName, String lastName,
                String mobileNumber) {
        super(email, password, firstName, lastName, mobileNumber);
        validatePhoneNumber(mobileNumber);
    }

    /**
     * Validates Australian mobile number format
     * @param phoneNumber 04XX XXX XXX pattern
     */
    private void validatePhoneNumber(String phoneNumber) {
        if (!phoneNumber.matches("^04\\d{2}\\s\\d{3}\\s\\d{3}$")) {
            throw new IllegalArgumentException("Invalid AU mobile format");
        }
    }

    // admin only methods
    public void resetSystemConfiguration() {
        System.out.println("Performing system reset...");
    }

    public void auditUserActivities() {
        System.out.println("Generating user activity report...");
    }
}
