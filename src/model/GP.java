package mpms.model;

import java.util.List;

public class GP {
    private String gpName;
    private String email;
    private List<Clinic> clinics;
    private String specialisation;
    private List<TimeSlot> availability;

    public GP(String gpName, String email,
              List<Clinic> clinics, String specialisation,
              List<TimeSlot> availability) {
        this.gpName         = gpName;
        this.email          = email;
        this.clinics        = clinics;
        this.specialisation = specialisation;
        this.availability   = availability;
    }

    public String getGpName() { return gpName; }
    public void setGpName(String gpName) { this.gpName = gpName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Clinic> getClinics() { return clinics; }
    public void setClinics(List<Clinic> clinics) { this.clinics = clinics; }
    public String getSpecialisation() { return specialisation; }
    public void setSpecialisation(String specialisation) { this.specialisation = specialisation; }
    public List<TimeSlot> getAvailability() { return availability; }
    public void setAvailability(List<TimeSlot> availability) { this.availability = availability; }
}
