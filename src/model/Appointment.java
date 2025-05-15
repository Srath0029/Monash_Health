package mpms.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private String gpName;
    private LocalDate date;
    private LocalTime time;
    private String clinicSuburb;
    private String status;
    private float penalty;

    public Appointment(String gpName,
                       LocalDate date, LocalTime time,
                       String clinicSuburb,
                       String status, float penalty) {
        this.gpName       = gpName;
        this.date         = date;
        this.time         = time;
        this.clinicSuburb = clinicSuburb;
        this.status       = status;
        this.penalty      = penalty;
    }

    public String getGpName() { return gpName; }
    public void setGpName(String gpName) { this.gpName = gpName; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }
    public String getClinicSuburb() { return clinicSuburb; }
    public void setClinicSuburb(String clinicSuburb) { this.clinicSuburb = clinicSuburb; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public float getPenalty() { return penalty; }
    public void setPenalty(float penalty) { this.penalty = penalty; }
}
