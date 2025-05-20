package src.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * Unified appointment entity with enhanced validation and cancellation policies
 * <mcsymbol name="Appointment" filename="Appointment.java" path="mpms feature 1 - 5 uncompleted/entity/Appointment.java" startline="5" type="class"></mcsymbol>
 */
public class Appointment {
    /** Unique appointment identifier */
    private String appointmentId;
    
    /** Associated clinic */
    private Clinic clinic;
    
    /** Treating general practitioner */
    private GP gp;
    
    /** Scheduled start time */
    private LocalDateTime startTime;
    
    /** Appointment duration in minutes */
    private int durationMinutes;
    
    /** Reason for appointment */
    private String reason;
    
    /** Patient record (null if available) */
    private Patient patient;
    
    /** Current status (Available/Booked/Cancelled) */
    private String status;
    
    /** Cancellation penalty amount */
    private float penalty;

    /**
     * Constructs a validated appointment instance
     * @param clinic          Associated clinic
     * @param gp              Treating GP
     * @param startTime       Scheduled start time
     * @param durationMinutes Duration in minutes (minimum 15)
     * @param reason          Medical reason
     * @param appointmentId  Unique identifier
     * @param penalty         Cancellation penalty
     */
    public Appointment(Clinic clinic, GP gp, 
                      LocalDateTime startTime, int durationMinutes,
                      String reason, String appointmentId, float penalty) {
        if (durationMinutes < 15) {
            throw new IllegalArgumentException("Minimum booking duration is 15 minutes");
        }
        this.appointmentId = appointmentId;
        this.clinic = clinic;
        this.gp = gp;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.reason = reason;
        this.penalty = penalty;
        this.status = "Available";
    }

    /**
     * Applies cancellation penalty policy based on timing
     */
    public void applyCancellationPolicy() {
        if (LocalDateTime.now().isAfter(startTime.minusHours(24))) {
            this.penalty = 30.0f;
        }
    }

    /**
     * Checks if cancellation qualifies as late cancellation
     * @return true if cancelled within 24hrs of appointment
     */
    public boolean isLateCancellation() {
        return "Cancelled".equals(status) && 
               LocalDateTime.now().isAfter(startTime.minusHours(24));
    }

    /**
     * Formats appointment details for display
     * @return Formatted string representation
     */
    @Override
    public String toString() {
        return String.format("Appointment #%s | %s | %s - %s",
                appointmentId,
                startTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                gp.getName(),
                clinic.getName());
    }

    /**
     * Converts appointment data for export
     * @return Map of export-ready data
     */
    public Map<String, Object> toExportMap() {
        return Map.of(
            "ID", appointmentId,
            "Patient", patient != null ? patient.getFullName() : "N/A",
            "GP", gp.getName(),
            "Time", startTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
            "Status", status,
            "Penalty", penalty
        );
    }
}
