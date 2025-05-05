// AppointmentSlot.java
public class AppointmentSlot {
    private static final int[] VALID_DURATIONS = {15, 25, 40, 60};

    public static boolean isValidDuration(int duration) {
        for (int d : VALID_DURATIONS) {
            if (d == duration) return true;
        }
        return false;
    }
}

