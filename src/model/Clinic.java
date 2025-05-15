package mpms.model;

import java.util.List;

public class Clinic {
    private String clinicName;
    private String suburb;
    private List<String> services;
    private String operatingHours;

    public Clinic(String clinicName, String suburb,
                  List<String> services, String operatingHours) {
        this.clinicName     = clinicName;
        this.suburb         = suburb;
        this.services       = services;
        this.operatingHours = operatingHours;
    }

    public String getClinicName() { return clinicName; }
    public void setClinicName(String clinicName) { this.clinicName = clinicName; }
    public String getSuburb() { return suburb; }
    public void setSuburb(String suburb) { this.suburb = suburb; }
    public List<String> getServices() { return services; }
    public void setServices(List<String> services) { this.services = services; }
    public String getOperatingHours() { return operatingHours; }
    public void setOperatingHours(String operatingHours) { this.operatingHours = operatingHours; }
}
