// GP.java
public class GP {
    private String name;
    private String clinic;
    private String suburb;
    private int capacity;

    public GP(String name, String clinic, String suburb, int capacity) {
        this.name = name;
        this.clinic = clinic;
        this.suburb = suburb;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public String getSuburb() { return suburb; }
    public int getCapacity() { return capacity; }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + " | Clinic: " + clinic + " | Suburb: " + suburb + " | Slots: " + capacity;
    }
}

