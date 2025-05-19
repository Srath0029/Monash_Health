package entity; // package entity;

private Integer maxDailySlots = 30;

import java.util.ArrayList;
import java.util.List;

/**
 * The Clinic class represents a medical clinic with a name, suburb, and a list of appointments.
 */
public class Clinic {
    private String clinicId;
    private String name;
    private String suburb;
    private List<Appointment> appointments = new ArrayList<>();

    /**
     * Constructs a Clinic with the specified name and suburb.
     *
     * @param name   the name of the clinic
     * @param suburb the suburb where the clinic is located
     */
    public Clinic(String clinicId, String name, String suburb) {
        this.clinicId = clinicId;
        this.name = name;
        this.suburb = suburb;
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

    /**
     * Adds an appointment to the clinic's list of appointments.
     *
     * @param appt the appointment to add
     */
    public void addAppointment(Appointment appt) {
        appointments.add(appt);
    }
}
