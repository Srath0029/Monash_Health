package model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Appointment Record Entity Class
 */
public class Appointment {
    private String appointmentId;
    private String patientId;
    private String gpName;
    private LocalDate date;
    private LocalTime time;
    private String clinicSuburb;
    private int duration;
    private String reason;
    private String status;
    private float penalty;

    public Appointment(String appointmentId,
                       String patientId,
                       String gpName,
                       LocalDate date,
                       LocalTime time,
                       String clinicSuburb,
                       int duration,
                       String reason,
                       String status,
                       float penalty) {
        this.appointmentId = appointmentId;
        this.patientId     = patientId;
        this.gpName        = gpName;
        this.date          = date;
        this.time          = time;
        this.clinicSuburb  = clinicSuburb;
        this.duration      = duration;
        this.reason        = reason;
        this.status        = status;
        this.penalty       = penalty;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getGpName() {
        return gpName;
    }

    public void setGpName(String gpName) {
        this.gpName = gpName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getClinicSuburb() {
        return clinicSuburb;
    }

    public void setClinicSuburb(String clinicSuburb) {
        this.clinicSuburb = clinicSuburb;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public float getPenalty() {
        return penalty;
    }

    public void setPenalty(float penalty) {
        this.penalty = penalty;
    }

    @Override
    public String toString() {
        return "Appointment{" +
               "appointmentId='" + appointmentId + '\'' +
               ", patientId='" + patientId + '\'' +
               ", gpName='" + gpName + '\'' +
               ", clinicSuburb='" + clinicSuburb + '\'' +
               ", date=" + date +
               ", time=" + time +
               ", duration=" + duration +
               ", reason='" + reason + '\'' +
               ", status='" + status + '\'' +
               ", penalty=" + penalty +
               '}';
    }
}
