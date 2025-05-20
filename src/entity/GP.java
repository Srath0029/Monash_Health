package src.entity;

import java.util.List;

/**
 * The GP class represents a General Practitioner (doctor) in the system.
 */
public class GP {
    private String gpId;
    private String name;
    private String specialty;
    private String email;
    private List<Clinic> clinics;
    private List<String> daysOff;
    private int slotCapacity;
    private List<TimeSlot> availability;

    public GP(String gpId, String name, String specialty, String email, 
             List<Clinic> clinics, List<String> daysOff, int slotCapacity,
             List<TimeSlot> availability) {
        this.gpId = gpId;
        this.name = name;
        this.specialty = specialty;
        this.email = email;
        this.clinics = clinics;
        this.daysOff = daysOff;
        this.slotCapacity = slotCapacity;
        this.availability = availability;
    }

    // Getters and setters
    public String getGpId() { return gpId; }
    public void setGpId(String gpId) { this.gpId = gpId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public List<Clinic> getClinics() { return clinics; }
    public void setClinics(List<Clinic> clinics) { this.clinics = clinics; }
    
    public List<String> getDaysOff() { return daysOff; }
    public void setDaysOff(List<String> daysOff) { this.daysOff = daysOff; }
    
    public int getSlotCapacity() { return slotCapacity; }
    public void setSlotCapacity(int slotCapacity) { this.slotCapacity = slotCapacity; }
    
    public List<TimeSlot> getAvailability() { return availability; }
    public void setAvailability(List<TimeSlot> availability) { this.availability = availability; }

    @Override
    public String toString() {
        return name + " (" + specialty + ") | Clinics: " + clinics + 
               " | Slots: " + slotCapacity + " | Availability: " + availability;
    }
}
