package ui;

import java.util.*;
import java.time.LocalDateTime;

public class AdminDashboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdminManager admin = new AdminManager();
        AppointmentManager am = new AppointmentManager();

        while (true) {
            System.out.println("\n== Admin Menu ==");
            System.out.println("1. Add GP");
            System.out.println("2. Delete GP");
            System.out.println("3. Update GP Capacity");
            System.out.println("4. Add Clinic");
            System.out.println("5. Update Clinic");
            System.out.println("6. Delete Clinic");
            System.out.println("7. List GPs by Suburb");
            System.out.println("8. List Clinics");
            System.out.println("9. Add Appointment");
            System.out.println("10. Cancel Appointment");
            System.out.println("11. List Appointments");
            System.out.println("0. Exit");
            System.out.print("Select: ");
            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 0: System.out.println("Bye!"); return;
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Clinics (comma): ");
                    List<String> clinics = Arrays.asList(sc.nextLine().split(","));
                    System.out.print("Specialisation: ");
                    String spec = sc.nextLine();
                    System.out.print("Days off (comma): ");
                    List<String> daysOff = Arrays.asList(sc.nextLine().split(","));
                    System.out.print("Slot capacity: ");
                    int cap = Integer.parseInt(sc.nextLine());
                    admin.addGP(new GP(name, email, clinics, spec, daysOff, cap));
                    break;
                case 2:
                    System.out.print("GP to delete: ");
                    admin.deleteGP(sc.nextLine()); break;
                case 3:
                    System.out.print("GP name: ");
                    String gp = sc.nextLine();
                    System.out.print("New cap: ");
                    int newCap = Integer.parseInt(sc.nextLine());
                    admin.updateGPCapacity(gp, newCap); break;
                case 4:
                    System.out.print("Clinic name: ");
                    String cn = sc.nextLine();
                    System.out.print("Suburb: ");
                    String sb = sc.nextLine();
                    System.out.print("Services: ");
                    String svc = sc.nextLine();
                    System.out.print("Hours: ");
                    String hrs = sc.nextLine();
                    admin.addClinic(new Clinic(cn, sb, svc, hrs));
                    break;
                case 5:
                    System.out.print("Clinic to update: ");
                    String cu = sc.nextLine();
                    System.out.print("New services: ");
                    String s = sc.nextLine();
                    System.out.print("New hours: ");
                    String h = sc.nextLine();
                    admin.updateClinic(cu, s, h); break;
                case 6:
                    System.out.print("Clinic to delete: ");
                    admin.deleteClinic(sc.nextLine()); break;
                case 7:
                    System.out.print("Suburb: ");
                    admin.listGPsBySuburb(sc.nextLine()); break;
                case 8: admin.listClinics(); break;
                case 9:
                    System.out.print("Patient name: ");
                    String p = sc.nextLine();
                    System.out.print("GP name: ");
                    String g = sc.nextLine();
                    GP found = admin.findGPByName(g);
                    if (found == null) {
                        System.out.println("❌ GP not found."); break;
                    }
                    System.out.print("Start time (YYYY-MM-DDTHH:MM): ");
                    LocalDateTime dt = LocalDateTime.parse(sc.nextLine());
                    am.addAppointment(new Appointment(p, found, dt));
                    break;
                case 10:
                    System.out.print("Cancel appointment for: ");
                    am.cancelAppointment(sc.nextLine(), LocalDateTime.now()); break;
                case 11:
                    am.listAppointments(); break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}

