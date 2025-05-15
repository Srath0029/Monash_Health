package mpms.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Patient extends User {
    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private List<Appointment> appointments = new ArrayList<>();

    public Patient(String email, String password,
                   String firstName, String lastName,
                   String mobileNumber,
                   LocalDate dateOfBirth, String gender,
                   String address) {
        super(email, password, firstName, lastName, mobileNumber);
        this.dateOfBirth = dateOfBirth;
        this.gender      = gender;
        this.address     = address;
    }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Appointment> getAppointments() { return appointments; }
    public void addAppointment(Appointment a) { this.appointments.add(a); }
}
