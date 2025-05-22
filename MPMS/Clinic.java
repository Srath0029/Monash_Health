import java.util.ArrayList;
import java.util.List;

/**
 * The Clinic class represents a medical clinic with extended attributes for administrative management.
 */
public class Clinic {
    private String name;
    private String suburb;
    private List<Appointment> appointments;
    private String availableServices;
    private String operatingHours;

    /**
     * Constructs a Clinic with the specified name and suburb.
     *
     * @param name   the name of the clinic
     * @param suburb the suburb where the clinic is located
     */
    public Clinic(String name, String suburb) {
        this.name = name;
        this.suburb = suburb;
        this.appointments = new ArrayList<>();
        this.availableServices = "General Practice, Vaccination, Health Check-ups";
        this.operatingHours = "Monday-Friday: 8:00 AM - 6:00 PM, Saturday: 9:00 AM - 1:00 PM";
    }

    /**
     * Constructs a Clinic with detailed information.
     *
     * @param name the name of the clinic
     * @param suburb the suburb where the clinic is located
     * @param availableServices the services available at the clinic
     * @param operatingHours the operating hours of the clinic
     */
    public Clinic(String name, String suburb, String availableServices, String operatingHours) {
        this.name = name;
        this.suburb = suburb;
        this.appointments = new ArrayList<>();
        this.availableServices = availableServices;
        this.operatingHours = operatingHours;
    }

    /**
     * Returns the name of the clinic.
     *
     * @return the clinic name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the clinic.
     *
     * @param name the new clinic name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the suburb of the clinic.
     *
     * @return the suburb name
     */
    public String getSuburb() {
        return suburb;
    }

    /**
     * Sets the suburb of the clinic.
     *
     * @param suburb the new suburb name
     */
    public void setSuburb(String suburb) {
        this.suburb = suburb;
    }

    /**
     * Returns the list of appointments at the clinic.
     *
     * @return the list of appointments
     */
    public List<Appointment> getAppointments() {
        return appointments;
    }

    /**
     * Returns the available services at the clinic.
     *
     * @return the available services
     */
    public String getAvailableServices() {
        return availableServices;
    }

    /**
     * Sets the available services at the clinic.
     *
     * @param availableServices the new available services
     */
    public void setAvailableServices(String availableServices) {
        this.availableServices = availableServices;
    }

    /**
     * Returns the operating hours of the clinic.
     *
     * @return the operating hours
     */
    public String getOperatingHours() {
        return operatingHours;
    }

    /**
     * Sets the operating hours of the clinic.
     *
     * @param operatingHours the new operating hours
     */
    public void setOperatingHours(String operatingHours) {
        this.operatingHours = operatingHours;
    }

    /**
     * Adds an appointment to the clinic's list of appointments.
     *
     * @param appt the appointment to add
     */
    public void addAppointment(Appointment appt) {
        appointments.add(appt);
    }

    /**
     * Removes an appointment from the clinic's list of appointments.
     *
     * @param appt the appointment to remove
     * @return true if the appointment was removed, false otherwise
     */
    public boolean removeAppointment(Appointment appt) {
        return appointments.remove(appt);
    }

    /**
     * Gets the total number of appointment slots at this clinic.
     *
     * @return the total number of appointment slots
     */
    public int getTotalSlots() {
        return appointments.size();
    }

    /**
     * Gets the number of available appointment slots at this clinic.
     *
     * @return the number of available slots
     */
    public int getAvailableSlots() {
        return (int) appointments.stream()
                .filter(Appointment::isAvailable)
                .count();
    }

    /**
     * Gets the number of booked appointment slots at this clinic.
     *
     * @return the number of booked slots
     */
    public int getBookedSlots() {
        return (int) appointments.stream()
                .filter(appt -> "Booked".equals(appt.getStatus()) || "Attended".equals(appt.getStatus()))
                .count();
    }

    /**
     * Checks if this clinic is equal to another clinic based on name and suburb.
     *
     * @param obj the object to compare
     * @return true if the clinics have the same name and suburb, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Clinic clinic = (Clinic) obj;
        return (name != null ? name.equals(clinic.name) : clinic.name == null) &&
                (suburb != null ? suburb.equals(clinic.suburb) : clinic.suburb == null);
    }

    /**
     * Returns a hash code for this clinic based on name and suburb.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        int result = name != null ? name.hashCode() : 0;
        result = 31 * result + (suburb != null ? suburb.hashCode() : 0);
        return result;
    }

    /**
     * Returns a string representation of the clinic.
     *
     * @return string representation
     */
    @Override
    public String toString() {
        return String.format("Clinic{name='%s', suburb='%s', totalSlots=%d, availableSlots=%d}",
                name, suburb, getTotalSlots(), getAvailableSlots());
    }
}