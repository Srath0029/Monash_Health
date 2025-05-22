

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a patient user with comprehensive personal details and appointment tracking.
 */
public class Patient extends User {
    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private String phone;
    private String medicareNumber;
    private String medicareExpiry;
    
    
    private List<Appointment> appointments = new ArrayList<>();

    public Patient(String id, String name, String email, String password,
                  String phone, String address, String medicareNumber, String medicareExpiry) {
        super(id, name, email, password);
        this.phone = phone;
        this.address = address;
        this.medicareNumber = medicareNumber;
        this.medicareExpiry = medicareExpiry;
    }

    // Enhanced date handling
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Appointment management
    public List<Appointment> getAppointments() {
        return new ArrayList<>(appointments);
    }

    public void addAppointment(Appointment appointment) {
        if (appointment != null && !appointments.contains(appointment)) {
            this.appointments.add(appointment);
            appointment.setPatient(this);  //
        }
    }

    public void removeAppointment(Appointment appointment) {
        this.appointments.remove(appointment);
    }

    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMedicareNumber() {
        return medicareNumber;
    }
    
    public void setMedicareNumber(String medicareNumber) {
        this.medicareNumber = medicareNumber;
    }

    public String getMedicareExpiry() {
        return medicareExpiry;
    }
    
    public void setMedicareExpiry(String medicareExpiry) {
        this.medicareExpiry = medicareExpiry;
    }
}
