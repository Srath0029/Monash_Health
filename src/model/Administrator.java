package mpms.model;

public class Administrator extends User {
    public Administrator(String email, String password,
                         String firstName, String lastName,
                         String mobileNumber) {
        super(email, password, firstName, lastName, mobileNumber);
    }
    // 无额外字段
}
