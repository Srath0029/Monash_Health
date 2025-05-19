// GP.java
import java.util.List;

public class GP {
    private String name;
    private String email;
    private List<String> clinics;
    private String specialisation;
    private List<String> daysOff;
    private int slotCapacity;

    public GP(String name, String email, List<String> clinics, String specialisation, List<String> daysOff, int slotCapacity) {
        this.name = name;
        this.email = email;
        this.clinics = clinics;
        this.specialisation = specialisation;
        this.daysOff = daysOff;
        this.slotCapacity = slotCapacity;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<String> getClinics() { return clinics; }
    public String getSpecialisation() { return specialisation; }
    public List<String> getDaysOff() { return daysOff; }
    public int getSlotCapacity() { return slotCapacity; }

    public void setSlotCapacity(int cap) { this.slotCapacity = cap; }

    @Override
    public String toString() {
        return name + " (" + specialisation + ") | Clinics: " + clinics + " | Slots: " + slotCapacity;
    }
}


