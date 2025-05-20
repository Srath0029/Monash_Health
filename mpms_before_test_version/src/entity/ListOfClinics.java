package entity; // package entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to create and provide a list of clinics with sample appointments.
 */
public class ListOfClinics {

    /**
     * Creates a list of clinics.
     *
     * @return a list of Clinic objects
     */
    public static List<Clinic> createClinics() {
        List<Clinic> clinics = new ArrayList<>();
        GP gp1 = new GP("Dr Smith");
        GP gp2 = new GP("Dr Taylor");
        GP gp3 = new GP("Dr Johnson");

        Clinic c1 = new Clinic("Monash Health", "Clayton");

        LocalDateTime baseDate = LocalDateTime.now().plusDays(1).withSecond(0).withNano(0);

        c1.addAppointment(new Appointment(c1, gp1, baseDate.withHour(9).withMinute(0), 30, "General Checkup"));         // 09:00 - 09:30
        c1.addAppointment(new Appointment(c1, gp1, baseDate.withHour(9).withMinute(30), 30, "Vaccination"));             // 09:30 - 10:00
        c1.addAppointment(new Appointment(c1, gp1, baseDate.withHour(10).withMinute(0), 30, "Consultation"));            // 10:00 - 10:30
        c1.addAppointment(new Appointment(c1, gp1, baseDate.withHour(10).withMinute(15), 30, "Follow-up"));              // 10:15 - 10:45
        c1.addAppointment(new Appointment(c1, gp2, baseDate.withHour(10).withMinute(0), 30, "Dental Check"));            // 10:00 - 10:30
        c1.addAppointment(new Appointment(c1, gp2, baseDate.withHour(11).withMinute(0), 30, "Blood Test"));              // 11:00 - 11:30
        c1.addAppointment(new Appointment(c1, gp3, baseDate.withHour(14).withMinute(0), 45, "Specialist Consultation")); // 14:00 - 14:45
        c1.addAppointment(new Appointment(c1, gp3, baseDate.withHour(15).withMinute(0), 30, "Follow-up"));               // 15:00 - 15:30

        clinics.add(c1);
        return clinics;
    }
}
