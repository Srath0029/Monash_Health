/**
 * The GP class represents a General Practitioner (doctor) in the system with extended attributes.
 */
public class GP {

    /**
     * The name of the General Practitioner.
     */
    private String name;

    /**
     * The email address of the General Practitioner.
     */
    private String email;

    /**
     * The specialisation of the General Practitioner.
     */
    private String specialisation;

    /**
     * The availability or days off for the General Practitioner.
     */
    private String availability;

    /**
     * Constructs a GP with the specified name.
     *
     * @param name the name of the GP
     */
    public GP(String name) {
        this.name = name;
        this.email = "";
        this.specialisation = "General Practice";
        this.availability = "Monday-Friday";
    }

    /**
     * Constructs a GP with detailed information.
     *
     * @param name           the name of the GP
     * @param email          the email of the GP
     * @param specialisation the specialisation of the GP
     * @param availability   the availability of the GP
     */
    public GP(String name, String email, String specialisation, String availability) {
        this.name = name;
        this.email = email;
        this.specialisation = specialisation;
        this.availability = availability;
    }

    /**
     * Returns the name of the GP.
     *
     * @return the GP's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the GP.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the email of the GP.
     *
     * @return the GP's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the GP.
     *
     * @param email the new email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns the specialisation of the GP.
     *
     * @return the GP's specialisation
     */
    public String getSpecialisation() {
        return specialisation;
    }

    /**
     * Sets the specialisation of the GP.
     *
     * @param specialisation the new specialisation
     */
    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    /**
     * Returns the availability of the GP.
     *
     * @return the GP's availability
     */
    public String getAvailability() {
        return availability;
    }

    /**
     * Sets the availability of the GP.
     *
     * @param availability the new availability
     */
    public void setAvailability(String availability) {
        this.availability = availability;
    }

    /**
     * Checks if this GP is equal to another GP based on name.
     *
     * @param obj the object to compare
     * @return true if the GPs have the same name, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        GP gp = (GP) obj;
        return name != null ? name.equals(gp.name) : gp.name == null;
    }

    /**
     * Returns a hash code for this GP based on the name.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }

    /**
     * Returns a string representation of the GP.
     *
     * @return string representation
     */
    @Override
    public String toString() {
        return String.format("GP{name='%s', email='%s', specialisation='%s', availability='%s'}",
                name, email, specialisation, availability);
    }
}