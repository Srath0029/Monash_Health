package mpms.entity;

/**
 * Simple Time Period Model: For Reporting Peak Hour Statistics
 */
public class TimeSlot {
    private int hour;
    private int count;

    public TimeSlot(int hour, int count) {
        this.hour = hour;
        this.count = count;
    }

    public int getHour() { return hour; }
    public void setHour(int hour) { this.hour = hour; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    @Override
    public String toString() {
        return String.format("%02d:00 - %02d:00 (%d)", hour, (hour + 1) % 24, count);
    }
}