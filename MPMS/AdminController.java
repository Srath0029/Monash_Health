import java.time.LocalDateTime;
import java.util.*;

/**
 * Controller class for administrative functions including clinic and GP management.
 */
public class AdminController {
    private List<Clinic> clinics;
    private List<GP> allGPs;

    /**
     * Constructs an AdminController with the provided list of clinics.
     *
     * @param clinics the list of clinics to manage
     */
    public AdminController(List<Clinic> clinics) {
        this.clinics = clinics;
        this.allGPs = new ArrayList<>();
        // Initialize with existing GPs from clinics
        initializeGPs();
    }

    /**
     * Initializes the GP list from existing clinic appointments.
     */
    private void initializeGPs() {
        Set<String> gpNames = new HashSet<>();
        for (Clinic clinic : clinics) {
            for (Appointment appt : clinic.getAppointments()) {
                if (!gpNames.contains(appt.getGp().getName())) {
                    allGPs.add(appt.getGp());
                    gpNames.add(appt.getGp().getName());
                }
            }
        }
    }

    /**
     * Creates a new clinic.
     *
     * @param name the clinic name
     * @param suburb the clinic suburb
     * @return the created clinic
     */
    public Clinic createClinic(String name, String suburb) {
        Clinic newClinic = new Clinic(name, suburb);
        clinics.add(newClinic);
        return newClinic;
    }

    /**
     * Updates clinic details.
     *
     * @param clinic the clinic to update
     * @param name the new name
     * @param suburb the new suburb
     * @return true if update was successful
     */
    public boolean updateClinic(Clinic clinic, String name, String suburb) {
        if (clinic != null) {
            clinic.setName(name);
            clinic.setSuburb(suburb);
            return true;
        }
        return false;
    }

    /**
     * Deletes a clinic if it has no future appointments.
     *
     * @param clinic the clinic to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteClinic(Clinic clinic) {
        if (clinic == null) return false;

        // Check if clinic has future appointments
        LocalDateTime now = LocalDateTime.now();
        for (Appointment appt : clinic.getAppointments()) {
            if (appt.getStartTime().isAfter(now) && appt.getPatient() != null) {
                return false; // Cannot delete clinic with future appointments
            }
        }

        return clinics.remove(clinic);
    }

    /**
     * Creates a new GP.
     *
     * @param name the GP name
     * @param email the GP email
     * @param specialisation the GP specialisation
     * @param availability the GP availability/days off
     * @return the created GP
     */
    public GP createGP(String name, String email, String specialisation, String availability) {
        GP newGP = new GP(name);
        newGP.setEmail(email);
        newGP.setSpecialisation(specialisation);
        newGP.setAvailability(availability);
        allGPs.add(newGP);
        return newGP;
    }

    /**
     * Updates GP details.
     *
     * @param gp the GP to update
     * @param name the new name
     * @param email the new email
     * @param specialisation the new specialisation
     * @param availability the new availability
     * @return true if update was successful
     */
    public boolean updateGP(GP gp, String name, String email, String specialisation, String availability) {
        if (gp != null) {
            gp.setName(name);
            gp.setEmail(email);
            gp.setSpecialisation(specialisation);
            gp.setAvailability(availability);
            return true;
        }
        return false;
    }

    /**
     * Deletes a GP if they have no future appointments.
     *
     * @param gp the GP to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteGP(GP gp) {
        if (gp == null) return false;

        // Check if GP has future appointments
        LocalDateTime now = LocalDateTime.now();
        for (Clinic clinic : clinics) {
            for (Appointment appt : clinic.getAppointments()) {
                if (appt.getGp().equals(gp) && appt.getStartTime().isAfter(now) && appt.getPatient() != null) {
                    return false; // Cannot delete GP with future appointments
                }
            }
        }

        return allGPs.remove(gp);
    }

    /**
     * Assigns a GP to a clinic by creating appointment slots.
     *
     * @param gp the GP to assign
     * @param clinic the clinic to assign to
     * @param startDate the start date for appointments
     * @param endDate the end date for appointments
     * @param startHour the start hour (24-hour format)
     * @param endHour the end hour (24-hour format)
     * @param durationMinutes the duration of each appointment slot
     * @param reason the default reason for appointments
     * @return number of appointment slots created
     */
    public int assignGPToClinic(GP gp, Clinic clinic, LocalDateTime startDate, LocalDateTime endDate,
                                int startHour, int endHour, int durationMinutes, String reason) {
        int slotsCreated = 0;
        final LocalDateTime[] current = {startDate.withHour(startHour).withMinute(0).withSecond(0).withNano(0)};

        while (!current[0].isAfter(endDate)) {
            if (current[0].getHour() >= startHour && current[0].getHour() < endHour) {
                // Check if slot already exists
                boolean exists = clinic.getAppointments().stream()
                        .anyMatch(appt -> appt.getGp().equals(gp) && appt.getStartTime().equals(current[0]));

                if (!exists) {
                    Appointment newAppt = new Appointment(clinic, gp, current[0], durationMinutes, reason);
                    clinic.addAppointment(newAppt);
                    slotsCreated++;
                }
            }

            current[0] = current[0].plusMinutes(durationMinutes);

            // Move to next day if we've reached end hour
            if (current[0].getHour() >= endHour) {
                current[0] = current[0].plusDays(1).withHour(startHour).withMinute(0);
            }
        }

        return slotsCreated;
    }

    /**
     * Cancels a patient's appointment (admin cancellation).
     *
     * @param appointment the appointment to cancel
     * @param reason the reason for cancellation
     * @return true if cancellation was successful
     */
    public boolean cancelPatientAppointment(Appointment appointment, String reason) {
        if (appointment != null && appointment.getPatient() != null) {
            appointment.setStatus("Cancelled by Clinic - " + reason);
            return true;
        }
        return false;
    }

    /**
     * Gets all appointments for a specific clinic within a date range.
     *
     * @param clinic the clinic
     * @param startDate the start date
     * @param endDate the end date
     * @return list of appointments
     */
    public List<Appointment> getClinicAppointments(Clinic clinic, LocalDateTime startDate, LocalDateTime endDate) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment appt : clinic.getAppointments()) {
            if (!appt.getStartTime().isBefore(startDate) && !appt.getStartTime().isAfter(endDate)) {
                result.add(appt);
            }
        }
        result.sort(Comparator.comparing(Appointment::getStartTime));
        return result;
    }

    /**
     * Gets availability statistics for a clinic.
     *
     * @param clinic the clinic
     * @param startDate the start date
     * @param endDate the end date
     * @return availability statistics
     */
    public AvailabilityStats getAvailabilityStats(Clinic clinic, LocalDateTime startDate, LocalDateTime endDate) {
        int totalSlots = 0;
        int bookedSlots = 0;
        int availableSlots = 0;
        int cancelledSlots = 0;

        for (Appointment appt : clinic.getAppointments()) {
            if (!appt.getStartTime().isBefore(startDate) && !appt.getStartTime().isAfter(endDate)) {
                totalSlots++;
                if ("Available".equals(appt.getStatus())) {
                    availableSlots++;
                } else if ("Booked".equals(appt.getStatus()) || "Attended".equals(appt.getStatus())) {
                    bookedSlots++;
                } else if (appt.getStatus().contains("Cancelled")) {
                    cancelledSlots++;
                }
            }
        }

        return new AvailabilityStats(totalSlots, bookedSlots, availableSlots, cancelledSlots);
    }

    /**
     * Updates appointment slot duration and availability.
     *
     * @param clinic the clinic
     * @param gp the GP
     * @param date the date
     * @param newDuration the new duration in minutes
     * @return number of slots updated
     */
    public int updateAppointmentSlots(Clinic clinic, GP gp, LocalDateTime date, int newDuration) {
        int updated = 0;
        LocalDateTime startOfDay = date.withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime endOfDay = startOfDay.plusDays(1);

        for (Appointment appt : clinic.getAppointments()) {
            if (appt.getGp().equals(gp) &&
                    !appt.getStartTime().isBefore(startOfDay) &&
                    appt.getStartTime().isBefore(endOfDay) &&
                    "Available".equals(appt.getStatus())) {

                appt.setDurationMinutes(newDuration);
                updated++;
            }
        }

        return updated;
    }

    /**
     * Gets a list of all clinics.
     *
     * @return list of clinics
     */
    public List<Clinic> getAllClinics() {
        return new ArrayList<>(clinics);
    }

    /**
     * Gets a list of all GPs.
     *
     * @return list of GPs
     */
    public List<GP> getAllGPs() {
        return new ArrayList<>(allGPs);
    }

    /**
     * Finds a clinic by name.
     *
     * @param name the clinic name
     * @return the clinic if found, null otherwise
     */
    public Clinic findClinicByName(String name) {
        return clinics.stream()
                .filter(clinic -> clinic.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    /**
     * Finds a GP by name.
     *
     * @param name the GP name
     * @return the GP if found, null otherwise
     */
    public GP findGPByName(String name) {
        return allGPs.stream()
                .filter(gp -> gp.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    /**
     * Gets GPs working at a specific clinic.
     *
     * @param clinic the clinic
     * @return list of GPs working at the clinic
     */
    public List<GP> getGPsAtClinic(Clinic clinic) {
        Set<GP> gpsAtClinic = new HashSet<>();
        for (Appointment appt : clinic.getAppointments()) {
            gpsAtClinic.add(appt.getGp());
        }
        return new ArrayList<>(gpsAtClinic);
    }

    /**
     * Inner class to hold availability statistics.
     */
    public static class AvailabilityStats {
        private int totalSlots;
        private int bookedSlots;
        private int availableSlots;
        private int cancelledSlots;

        public AvailabilityStats(int totalSlots, int bookedSlots, int availableSlots, int cancelledSlots) {
            this.totalSlots = totalSlots;
            this.bookedSlots = bookedSlots;
            this.availableSlots = availableSlots;
            this.cancelledSlots = cancelledSlots;
        }

        public int getTotalSlots() { return totalSlots; }
        public int getBookedSlots() { return bookedSlots; }
        public int getAvailableSlots() { return availableSlots; }
        public int getCancelledSlots() { return cancelledSlots; }

        public double getBookingRate() {
            return totalSlots > 0 ? (bookedSlots * 100.0) / totalSlots : 0;
        }

        public double getAvailabilityRate() {
            return totalSlots > 0 ? (availableSlots * 100.0) / totalSlots : 0;
        }

        @Override
        public String toString() {
            return String.format("Total: %d, Booked: %d (%.1f%%), Available: %d (%.1f%%), Cancelled: %d",
                    totalSlots, bookedSlots, getBookingRate(), availableSlots, getAvailabilityRate(), cancelledSlots);
        }
    }
}
