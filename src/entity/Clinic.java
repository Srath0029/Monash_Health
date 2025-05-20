package src.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * Medical clinic entity with complete service details
 * <mcsymbol name="Clinic" filename="Clinic.java" path="mpms feature 1 - 5 uncompleted/entity/Clinic.java" startline="6" type="class"></mcsymbol>
 */
public class Clinic {
    private String clinicId;
    private String name;
    private String suburb;
    private String services;
    private String operatingHours;
    private List<Appointment> appointments = new ArrayList<>();

    /**
     * Constructs clinic with full details
     * @param clinicId        Unique identifier
     * @param name           Clinic name
     * @param suburb         Location suburb
     * @param services       Offered services (comma-separated)
     * @param operatingHours Business hours
     */
    public Clinic(String clinicId, String name, 
                 String suburb, String services,
                 String operatingHours) {
        this.clinicId = clinicId;
        this.name = name;
        this.suburb = suburb;
        this.services = services;
        this.operatingHours = operatingHours;
    }

    /**
     * Updates clinic service offerings
     * @param newServices Updated service list
     */
    public void updateServices(String newServices) {
        this.services = newServices;
    }

    /**
     * Modifies operating hours
     * @param newHours New operating schedule
     */
    public void setOperatingHours(String newHours) {
        this.operatingHours = newHours;
    }

    // judge the appointment number
    public void addAppointment(Appointment appt) {
        if (appointments.size() >= 30) {
            throw new IllegalStateException("Daily appointment capacity reached");
        }
        appointments.add(appt);
    }

    /**
     * Generates formatted clinic information
     */
    @Override
    public String toString() {
        return String.format("%s Clinic | %s | Services: %s | Hours: %s",
                name, suburb, services, operatingHours);
    }

    public String getClinicId() { return clinicId; }
    /**
     * Returns the name of the clinic.
     *
     * @return the clinic name
     */
    public String getName() { return name; }

    /**
     * Returns the suburb of the clinic.
     *
     * @return the suburb name
     */
    public String getSuburb() { return suburb; }

    /**
     * Returns the list of appointments at the clinic.
     *
     * @return the list of appointments
     */
    public List<Appointment> getAppointments() { return appointments; }
}
