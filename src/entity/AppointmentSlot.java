package src.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;

public class AppointmentSlot {
    private String clinicName;
    private String gpName;
    private LocalDate date;
    private LocalTime time;
    private Duration duration;
    private boolean availability;
    private String reason;
    private String clinicSuburb;

    public AppointmentSlot(String clinicName, String gpName,
                           LocalDate date, LocalTime time,
                           Duration duration, boolean availability,
                           String reason, String clinicSuburb) {
        this.clinicName   = clinicName;
        this.gpName       = gpName;
        this.date         = date;
        this.time         = time;
        this.duration     = duration;
        this.availability = availability;
        this.reason       = reason;
        this.clinicSuburb = clinicSuburb;
    }

    public String getClinicName() { return clinicName; }
    public void setClinicName(String clinicName) { this.clinicName = clinicName; }
    public String getGpName() { return gpName; }
    public void setGpName(String gpName) { this.gpName = gpName; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }
    public Duration getDuration() { return duration; }
    public void setDuration(Duration duration) { this.duration = duration; }
    public boolean isAvailability() { return availability; }
    public void setAvailability(boolean availability) { this.availability = availability; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getClinicSuburb() { return clinicSuburb; }
    public void setClinicSuburb(String clinicSuburb) { this.clinicSuburb = clinicSuburb; }
}
