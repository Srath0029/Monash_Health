package src.manager;

import java.util.*;
import java.time.LocalDateTime;

public class AppointmentManager {
    private List<Appointment> appointments = new ArrayList<>();

    public void addAppointment(Appointment a) {
        appointments.add(a);
        System.out.println("✅ Appointment added.");
    }

    public void cancelAppointment(String patientName, LocalDateTime now) {
        for (Appointment a : appointments) {
            if (a.getPatientName().equalsIgnoreCase(patientName)) {
                if (a.getStartTime().isAfter(now)) {
                    appointments.remove(a);
                    new Notification("Appointment for " + patientName + " has been cancelled.").send();
                    System.out.println("✅ Appointment cancelled.");
                    return;
                } else {
                    System.out.println("❌ Too late to cancel.");
                    return;
                }
            }
        }
        System.out.println("❌ No appointment found.");
    }

    public void listAppointments() {
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }
}
