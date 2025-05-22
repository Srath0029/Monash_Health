/**
 * The GP class represents a General Practitioner (doctor) in the system.
 */
public class GP {

    /**
     * The name of the General Practitioner.
     */
    private String name;

    /**
     * Constructs a GP with the specified name.
     *
     * @param name the name of the GP
     */
    public GP(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the GP.
     *
     * @return the GP's name
     */
    public String getName() {
        return name;
    }
}
