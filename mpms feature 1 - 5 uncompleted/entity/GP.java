package entity;
/**
 * The GP class represents a General Practitioner (doctor) in the system.
 */
public class GP {

    /**
     * The name of the General Practitioner.
     */
    private String gpId;
    private String name;
    private String specialty;
    /**
     * Constructs a GP with the specified name.
     *
     * @param name the name of the GP
     */
    public GP(String gpId, String name, String specialty) {
        this.gpId = gpId;
        this.name = name;
        this.specialty = specialty;
    }

    // Getters and setters
    public String getGpId() { return gpId; }
    public void setGpId(String gpId) { this.gpId = gpId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
}
