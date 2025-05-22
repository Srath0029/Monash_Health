import java.time.LocalDateTime;

/**
 * Represents a medical appointment at a clinic with a general practitioner (GP).
 * Enhanced with additional administrative features.
 */
public class Appointment {
    private Clinic clinic;
    private GP gp;
    private LocalDateTime startTime;
    private int durationMinutes;
    private String reason;
    private Patient patient;
    private String status;

    /**
     * Constructs a new appointment.
     *
     * @param clinic          the clinic where the appointment takes place
     * @param gp              the general practitioner for the appointment
     * @param startTime       the start time of the appointment
     * @param durationMinutes the duration of the appointment in minutes
     * @param reason          the reason for the appointment
     */

    public Appointment(Clinic clinic, GP gp, LocalDateTime startTime, int durationMinutes, String reason) {
        this.clinic = clinic;
        this.gp = gp;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.reason = reason;
        this.status = "Available";
    }

    /**
     * Checks if the appointment is currently available.
     *
     * @return true if the appointment is available, false otherwise
     */
    public boolean isAvailable() {
        return status.equals("Available");
    }

    /**
     * Checks if the appointment conflicts with a given time (exact match only).
     *
     * @param time the time to check
     * @return true if the time conflicts (exact start time), false otherwise
     */
    public boolean isConflictWith(LocalDateTime time) {
        return startTime.equals(time);
    }

    /**
     * Books the appointment for a given patient.
     *
     * @param patient the patient booking the appointment
     */
    public void book(Patient patient) {
        this.patient = patient;
        this.status = "Booked";
    }

    /**
     * Sets the status of the appointment.
     *
     * @param status the new status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Cancels the appointment by setting status to cancelled by patient.
     */
    public void cancelByPatient() {
        this.status = "Cancelled by Patient";
    }

    /**
     * Sets the duration of the appointment.
     *
     * @param durationMinutes the new duration in minutes
     */
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    /**
     * Sets the start time of the appointment.
     *
     * @param startTime the new start time
     */
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    /**
     * Sets the GP for the appointment.
     *
     * @param gp the new GP
     */
    public void setGp(GP gp) {
        this.gp = gp;
    }

    /**
     * Sets the clinic for the appointment.
     *
     * @param clinic the new clinic
     */
    public void setClinic(Clinic clinic) {
        this.clinic = clinic;
    }

    /**
     * Sets the patient for the appointment.
     *
     * @param patient the new patient
     */
    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    /**
     * Returns the clinic where the appointment is scheduled.
     *
     * @return the clinic
     */
    public Clinic getClinic() {
        return clinic;
    }

    /**
     * Returns the general practitioner for this appointment.
     *
     * @return the GP
     */
    public GP getGp() {
        return gp;
    }

    /**
     * Returns the start time of the appointment.
     *
     * @return the start time
     */
    public LocalDateTime getStartTime() {
        return startTime;
    }

    /**
     * Returns the duration of the appointment in minutes.
     *
     * @return the duration in minutes
     */
    public int getDurationMinutes() {
        return durationMinutes;
    }

    /**
     * Returns the reason for the appointment.
     *
     * @return the reason
     */
    public String getReason() {
        return reason;
    }

    /**
     * Returns the patient who booked the appointment, or null if unbooked.
     *
     * @return the patient or null
     */
    public Patient getPatient() {
        return patient;
    }

    /**
     * Returns the current status of the appointment (e.g., "Available", "Booked").
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Checks if the appointment is upcoming (booked and in the future).
     *
     * @return true if the appointment is upcoming, false otherwise
     */
    public boolean isUpcoming() {
        return "Booked".equals(status) && startTime.isAfter(java.time.LocalDateTime.now());
    }

    /**
     * Checks if the appointment is in the past or cancelled.
     *
     * @return true if the appointment is previous, false otherwise
     */
    public boolean isPrevious() {
        return startTime.isBefore(java.time.LocalDateTime.now()) ||
                status.contains("Cancelled") ||
                "Attended".equals(status);
    }

    /**
     * Gets the formatted date and time for display.
     *
     * @return formatted date and time string
     */
    public String getFormattedDateTime() {
        return startTime.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a"));
    }

    /**
     * Sets the reason for the appointment.
     *
     * @param reason the reason to set
     */
    public void setReason(String reason) {
        this.reason = reason;
    }

    /**
     * Gets the end time of the appointment.
     *
     * @return the end time
     */
    public LocalDateTime getEndTime() {
        return startTime.plusMinutes(durationMinutes);
    }

    /**
     * Checks if the appointment overlaps with another time period.
     *
     * @param otherStart the start time of the other period
     * @param otherEnd the end time of the other period
     * @return true if there is an overlap, false otherwise
     */
    public boolean overlapsWith(LocalDateTime otherStart, LocalDateTime otherEnd) {
        LocalDateTime thisEnd = getEndTime();
        return startTime.isBefore(otherEnd) && thisEnd.isAfter(otherStart);
    }

    /**
     * Marks the appointment as attended.
     */
    public void markAttended() {
        this.status = "Attended";
    }

    /**
     * Checks if this appointment is equal to another appointment.
     *
     * @param obj the object to compare
     * @return true if appointments are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Appointment that = (Appointment) obj;
        return durationMinutes == that.durationMinutes &&
                clinic.equals(that.clinic) &&
                gp.equals(that.gp) &&
                startTime.equals(that.startTime);
    }

    /**
     * Returns a hash code for this appointment.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        int result = clinic.hashCode();
        result = 31 * result + gp.hashCode();
        result = 31 * result + startTime.hashCode();
        result = 31 * result + durationMinutes;
        return result;
    }

    /**
     * Returns a string representation of the appointment.
     *
     * @return string representation
     */
    @Override
    public String toString() {
        return String.format("Appointment{clinic='%s', gp='%s', startTime=%s, duration=%d min, status='%s'}",
                clinic.getName(), gp.getName(), getFormattedDateTime(), durationMinutes, status);
    }
}
