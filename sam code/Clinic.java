//Clinic
public class Clinic {
    private String name;
    private String suburb;
    private String services;
    private String hours;

    public Clinic(String name, String suburb, String services, String hours) {
        this.name = name;
        this.suburb = suburb;
        this.services = services;
        this.hours = hours;
    }

    public String getName() { return name; }
    public String getSuburb() { return suburb; }
    public String getServices() { return services; }
    public String getHours() { return hours; }

    public void setServices(String s) { this.services = s; }
    public void setHours(String h) { this.hours = h; }

    @Override
    public String toString() {
        return name + " | " + suburb + " | Services: " + services + " | Hours: " + hours;
    }
}

