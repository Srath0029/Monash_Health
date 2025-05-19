//Appointment 
import java.time.LocalDateTime;

public class Appointment {
    private String patientName;
    private GP gp;
    private LocalDateTime startTime;

    public Appointment(String patientName, GP gp, LocalDateTime startTime) {
        this.patientName = patientName;
        this.gp = gp;
        this.startTime = startTime;
    }

    public String getPatientName() { return patientName; }
    public GP getGP() { return gp; }
    public LocalDateTime getStartTime() { return startTime; }

    @Override
    public String toString() {
        return "Appointment with " + gp.getName() + " for " + patientName + " at " + startTime;
    }
}