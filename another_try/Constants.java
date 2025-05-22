
/**
 * The Constants class stores common constant values used in the application,
 * such as default credentials for admin and patient users.
 */
public class Constants {

    /**
     * Default email address for the system administrator.
     */
    public static final String ADMIN_EMAIL = "admin@monash.edu";

    /**
     * Default password for the system administrator.
     */
    public static final String ADMIN_PASSWORD = "Admin1234!";

    public static final int CANCELLATION_DEADLINE_HOURS = 2;
    public static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
}
