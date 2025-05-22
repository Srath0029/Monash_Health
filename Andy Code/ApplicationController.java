import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The ApplicationController class is responsible for managing clinics and appointments.
 */
public class ApplicationController {
    private List<Clinic> clinics;

    /**
     * Constructs an ApplicationController with the provided list of clinics.
     *
     * @param clinics the list of clinics managed by the application
     */
    public ApplicationController(List<Clinic> clinics) {
        this.clinics = clinics;
    }

    /**
     * Returns a list of available appointments that match the given filters.
     *
     * @param suburb the suburb to filter clinics by (partial match allowed), or null for no filter
     * @param gpName the GP's name to filter by (partial match allowed), or null for no filter
     * @param date   the date to filter appointments by, or null for no date filter
     * @return a list of matching available appointments
     */
    public List<Appointment> getAvailableAppointments(String suburb, String gpName, LocalDateTime date) {
        List<Appointment> results = new ArrayList<>();
        for (Clinic clinic : clinics) {
            for (Appointment a : clinic.getAppointments()) {
                if (a.isAvailable()
                        && (suburb == null || clinic.getSuburb().contains(suburb))
                        && (gpName == null || a.getGp().getName().contains(gpName))
                        && (date == null || a.getStartTime().toLocalDate().equals(date.toLocalDate()))) {
                    results.add(a);
                }
            }
        }
        return results;
    }

    /**
     * Checks whether the given appointment time for a patient conflicts with any of their existing appointments.
     *
     * @param patient           the patient to check for
     * @param newStart          the proposed appointment start time
     * @param newDurationMinutes the duration of the proposed appointment
     * @return true if there is a conflict, false otherwise
     */
    public boolean hasConflict(Patient patient, LocalDateTime newStart, int newDurationMinutes) {
        LocalDateTime newEnd = newStart.plusMinutes(newDurationMinutes);

        for (Clinic clinic : clinics) {
            for (Appointment appt : clinic.getAppointments()) {
                if (appt.getPatient() != null && appt.getPatient().equals(patient)) {
                    LocalDateTime existStart = appt.getStartTime();
                    LocalDateTime existEnd = existStart.plusMinutes(appt.getDurationMinutes());

                    if (newStart.isBefore(existEnd) && newEnd.isAfter(existStart)) {
                        return true; // Conflict found
                    }
                }
            }
        }
        return false; // No conflict
    }

    /**
     * Attempts to book the given appointment for the specified patient.
     * The appointment must be available, start at least two hours in the future,
     * and not conflict with any existing appointments of the patient.
     *
     * @param appt    the appointment to book
     * @param patient the patient who wants to book the appointment
     * @return true if the appointment was successfully booked, false otherwise
     */
    public boolean bookAppointment(Appointment appt, Patient patient) {
        LocalDateTime now = LocalDateTime.now();
        if (appt.isAvailable() && appt.getStartTime().isAfter(now.plusHours(2))) {
            if (hasConflict(patient, appt.getStartTime(), appt.getDurationMinutes())) {
                return false; // Time conflict
            }
            appt.book(patient);
            return true;
        }
        return false;
    }

    /**
     * Returns all appointments that have been booked by the specified patient.
     *
     * @param patient the patient whose appointments to retrieve
     * @return a list of the patient's appointments
     */
    public List<Appointment> getAppointmentsByPatient(Patient patient) {
        List<Appointment> results = new ArrayList<>();
        for (Clinic clinic : clinics) {
            for (Appointment appt : clinic.getAppointments()) {
                if (appt.getPatient() != null && appt.getPatient().equals(patient)) {
                    results.add(appt);
                }
            }
        }
        return results;
    }
}
