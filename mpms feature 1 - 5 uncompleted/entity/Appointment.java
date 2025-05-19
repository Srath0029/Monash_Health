package entity; // package entity;

import java.time.LocalDateTime;

/**
 * Represents a medical appointment at a clinic with a general practitioner (GP).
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

    // region add from feature 4 and 5
    @OneToMany(mappedBy = "appointment")
    private Set<Notification> reminders = new HashSet<>();
    
    @Embedded
    private TimeSlot allocatedSlot;
    // endregion
}
