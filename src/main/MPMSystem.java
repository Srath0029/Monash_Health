package src.main;

import src.entity.Appointment;
import src.entity.Report;
import src.entity.AppointmentDistributionReport;
import src.repository.AppointmentRepository;
import src.service.ReportService;
import src.service.CsvExporter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Stream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

public class MPMSystem {
    private static List<src.entity.Clinic> clinics = new ArrayList<>(Arrays.asList(
        new src.entity.Clinic(
            "CL-001", 
            "Main Clinic",
            "Melbourne",
            List.of("General Practice"),
            "Mon-Fri 9AM-5PM"
        ),
        new src.entity.Clinic(
            "CL-002",
            "Children's Clinic", 
            "Clayton",
            List.of("Pediatrics"),
            "Mon-Sat 8AM-6PM"
        )
    ));

    private static src.controller.ApplicationController appController;
    private static Scanner scanner = new Scanner(System.in);


    static {
        clinics = new ArrayList<>();
        clinics.add(new Clinic("CL-001", "Main Clinic", "Melbourne", "General", "Mon-Fri 9-5"));
        clinics.add(new Clinic("CL-002", "Children's Clinic", "Clayton", "Pediatrics", "Mon-Sat 8-6"));
        appController = new ApplicationController(clinics);
    }
    /**
     * Main method.
     * @param args
     */
    public static void main(String[] args) {

        mainMenu:
        while (true) {
            System.out.println("=================================================");
            System.out.println("              Monash Clinic Login");
            System.out.println("=================================================");
            System.out.println("WELCOME TO MPMS LOGIN");
            System.out.println("Options:");
            System.out.println("[1] Login");
            System.out.println("[2] Register");
            System.out.println("[3] Exit");
            System.out.print("\nEnter your choice [1-3]: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    loginScreen();
                    break;
                case "2":
                    System.out.println("Register function is not implemented yet.\n");
                    break;
                case "3":
                    System.out.println("Exiting the system. Goodbye!");
                    break mainMenu;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3.\n");
            }
        }

        scanner.close();
    }

    /**
     * Show the login screen.
     */
    private static void loginScreen() {
        
        AuthController authController = new AuthController(); 
        while (true) {
            System.out.println("---------------------------------------------------------------------------------");
            System.out.println("LOGIN");
            System.out.println("---------------------------------------------------------------------------------");
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            User user = authController.login(email, password);
            if (user == null) {
                System.out.println("Invalid email or password. Please try again.\n");
                continue;
            }

            if (user instanceof Admin) {
                System.out.println("Administrator logged in. No further interface implemented.\n");
                break;
            } else if (user instanceof entity.Patient) {
                patientDashboard((entity.Patient) user);
                break;
            } else {
                System.out.println("Unknown user type.\n");
                break;
            }
        }
    }

    /**
     * Show the patient dashboard screen.
     * @param patient patient
     */
    private static void patientDashboard(Patient patient) {
        while (true) {
            System.out.println("================================================= ");
            System.out.println("Patient Dashboard");
            System.out.println("=================================================");
            System.out.println("[1] Appointment Booking");
            System.out.println("[2] My Appointments");
            System.out.println("[3] Patient Profile");
            System.out.println("[B] Logout");
            System.out.print("\nEnter your choice [1-3] or B to logout: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                System.out.println("Logging out...\n");
                break;
            }

            switch (choice) {
                case "1":
                    appointmentBooking(patient);
                    break;
                case "2":
                    showMyAppointments(patient);
                    break;
                case "3":
                    System.out.println("Functionality not implemented yet.\n");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-3 or B.\n");
            }
        }
    }

    /**
     * Show the appointment booking screen.
     * @param patient patient
     */
    private static void appointmentBooking(entity.Patient patient) {
        LocalDateTime filterDate = LocalDateTime.now().plusDays(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
        String filterGP = null;
        String filterSuburb = null;

        while (true) {
            System.out.println("=================================================");
            System.out.println("Appointment Booking      ");
            System.out.println("=================================================");

            System.out.printf("Current Filters:\nDate: [%s]     GP: [%s]     Suburb: [%s]\n",
                    filterDate.toLocalDate().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    filterGP == null ? "All" : filterGP,
                    filterSuburb == null ? "All" : filterSuburb);
            System.out.println("\nWould you like to apply or modify filters?");
            System.out.println("[1] Change Date");
            System.out.println("[2] Select GP");
            System.out.println("[3] Select Clinic Suburb");
            System.out.println("[4] Clear All Filters");
            System.out.println("[5] Continue with current filters");
            System.out.println("Enter your choice [1-5] or B to return Patient Dashboard: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                break ;
            }

            switch (choice) {
                case "1":
                    System.out.print("Enter date (dd/MM/yyyy): ");
                    String dateInput = scanner.nextLine().trim();
                    try {
                        filterDate = LocalDateTime.parse(dateInput + " 00:00", java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
                    } catch (Exception e) {
                        System.out.println("Invalid date format.");
                    }
                    break;
                case "2":
                    System.out.print("Enter GP name (or 'All'): ");
                    String gpInput = scanner.nextLine().trim();
                    filterGP = gpInput.equalsIgnoreCase("All") ? null : gpInput;
                    break;
                case "3":
                    System.out.print("Enter Clinic Suburb (or 'All'): ");
                    String suburbInput = scanner.nextLine().trim();
                    filterSuburb = suburbInput.equalsIgnoreCase("All") ? null : suburbInput;
                    break;
                case "4":
                    filterDate = LocalDateTime.now().plusDays(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
                    filterGP = null;
                    filterSuburb = null;
                    System.out.println("Filters cleared.");
                    break;
                case "5":
                    int f=browseAndBookAppointments(patient, filterDate, filterGP, filterSuburb);
                    if(f==0){
                        return;
                    }
                    else if(f==1) {
                        break;
                    }
                default:
                    System.out.println("Invalid choice. Please enter 1-5 or B.");
            }
        }
    }

    /**
     * Show available appointment screen.
     * @param filterDate date
     * @param filterGP GP
     * @param filterSuburb suburb
     * @return status
     */
    private static int browseAndBookAppointments(Patient patient, LocalDateTime filterDate, String filterGP, String filterSuburb) {
        List<Appointment> available = appController.getAvailableAppointments(filterSuburb, filterGP, filterDate);
        if (available.isEmpty()) {
            System.out.println("No available appointments found with current filters.");
            return 0;
        }

        while (true) {
            System.out.println("=================================================");
            System.out.println("AVAILABLE APPOINTMENTS      ");
            System.out.println("=================================================");


            for (int i = 0; i < available.size(); i++) {
                Appointment appt = available.get(i);
                String apptDate = appt.getStartTime().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                String apptTime = appt.getStartTime().format(java.time.format.DateTimeFormatter.ofPattern("hh:mm a"));
                System.out.printf("[%d] Clinic: %s | GP: %s\n    Date: %s | Time: %s | Duration: %d minutes\n    Status: %s | Suburb: %s\n",
                        i + 1,
                        appt.getClinic().getName(),
                        appt.getGp().getName(),
                        apptDate,
                        apptTime,
                        appt.getDurationMinutes(),
                        appt.getStatus().toUpperCase(),
                        appt.getClinic().getSuburb());
            }
            System.out.println("---------------------------------------------------------------------------------");
            System.out.println("[F] Apply New Filters [B] Back to Appointment Booking");
            System.out.print("Select an appointment to book [1-" + available.size() + "] or choose an option [F,B]: ");

            String choice = scanner.nextLine().trim();
            if (choice.equalsIgnoreCase("B")) {
                return 0;
            } else if (choice.equalsIgnoreCase("F")) {
                // return filter
                return 1;
            }

            try {
                int idx = Integer.parseInt(choice) - 1;
                if (idx >= 0 && idx < available.size()) {
                    Appointment selected = available.get(idx);
                    if (confirmAndBookAppointment(patient, selected)) {
                        return 0;
                    }
                } else {
                    System.out.println("Invalid selection.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            }
        }
    }

    /**
     * Show confirm screen
     * @param patient patient
     * @param appt appointment
     * @return
     */
    private static boolean confirmAndBookAppointment(Patient patient, Appointment appt) {
        String dateStr = appt.getStartTime().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String timeStr = appt.getStartTime().format(java.time.format.DateTimeFormatter.ofPattern("hh:mm a"));
        LocalDateTime cutoffTime = appt.getStartTime().minusHours(2);

        System.out.println("=================================================");
        System.out.println("APPOINTMENT BOOKING      ");
        System.out.println("=================================================");
        System.out.println("You are about to book the following appointment:");
        System.out.println("Clinic: " + appt.getClinic().getName());
        System.out.println("GP: " + appt.getGp().getName());
        System.out.println("Date: " + dateStr);
        System.out.println("Time: " + timeStr + " - " +
                appt.getStartTime().plusMinutes(appt.getDurationMinutes()).format(java.time.format.DateTimeFormatter.ofPattern("hh:mm a")));
        System.out.println("Duration: " + appt.getDurationMinutes() + " minutes");
        System.out.println("Suburb: " + appt.getClinic().getSuburb());

        System.out.print("Please enter the reason for your visit:\n> ");
        String reason = scanner.nextLine().trim();

        System.out.println("Note: The cut-off time for this appointment is");
        System.out.println("      " + cutoffTime.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a")) +
                " (2 hours before appointment)");

        System.out.print("Is this information correct? [Y/N]: ");
        String confirm = scanner.nextLine().trim();
        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Booking cancelled.");
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (appt.isAvailable() && appt.getStartTime().isAfter(now.plusHours(2))&&appController.bookAppointment(appt,patient)) {
            appt.setReason(reason);
            System.out.println("Your booking has been confirmed!");
            System.out.println();
            System.out.println("Clinic: " + appt.getClinic().getName());
            System.out.println("Address: 15 College Walk, " + appt.getClinic().getSuburb() + " VIC 3168");
            System.out.println("GP: " + appt.getGp().getName());
            System.out.println("Date: " + dateStr);
            System.out.println("Time: " + timeStr + " - " +
                    appt.getStartTime().plusMinutes(appt.getDurationMinutes()).format(java.time.format.DateTimeFormatter.ofPattern("hh:mm a")));
            System.out.println("Duration: " + appt.getDurationMinutes() + " minutes");
            System.out.println("Reason for Visit: " + reason);
            System.out.println();
            System.out.println("This confirmation has been sent to your email:");
            System.out.println(patient.getEmail());
            System.out.println("=================================================");
            System.out.println("please enter B to return Patient Dashboard        ");
            System.out.println("=================================================");
            Scanner innerScanner = new Scanner(System.in);
            while (true) {
                String input = innerScanner.nextLine().trim();
                if (input.equalsIgnoreCase("B")) break;
                System.out.println("Please enter B to return to Patient Dashboard.");
            }
            return true;
        } else {
            System.out.println("Sorry, the appointment is no longer available, the booking cut-off time has passed, or there is a conflicting appointment.");
            return false;
        }
    }

    /**
    * Show patient's appointments screen with enhanced functionality
    * @param patient patient
    */
    private static void showMyAppointments(Patient patient) {
        while (true) {
            System.out.println("=================================================");
            System.out.println("My Appointments");
            System.out.println("=================================================");
            System.out.println("[1] Review Upcoming Appointments");
            System.out.println("[2] Review Previous Appointments");
            System.out.println("[3] Cancel Appointment");
            System.out.println("[B] Back to Patient Dashboard");
            System.out.print("Enter your choice [1-3] or B: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                break;
            }

            switch (choice) {
                case "1":
                    showUpcomingAppointments(patient);
                    break;
                case "2":
                    showPreviousAppointments(patient);
                    break;
                case "3":
                    cancelAppointmentScreen(patient);
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-3 or B.");
            }
        }
    }

    /**
    * Shows upcoming appointments for the patient.
    *
    * @param patient the patient
    */
    private static void showUpcomingAppointments(Patient patient) {
        List<Appointment> upcomingAppointments = appController.getUpcomingAppointments(patient);

        if (upcomingAppointments.isEmpty()) {
            System.out.println("\n=== Upcoming Appointments ===");
            System.out.println("You have no upcoming appointments.");
            System.out.print("Press Enter to continue...");
            scanner.nextLine();
            return;
        }

        while (true) {
            System.out.println("\n=== Upcoming Appointments ===");
            for (int i = 0; i < upcomingAppointments.size(); i++) {
                Appointment appt = upcomingAppointments.get(i);
                System.out.printf("[%d] Clinic: %s | GP: %s\n    Date: %s | Duration: %d minutes\n    Status: %s | Suburb: %s\n",
                        i + 1,
                        appt.getClinic().getName(),
                        appt.getGp().getName(),
                        appt.getFormattedDateTime(),
                        appt.getDuration(), 
                        appt.getStatus().toUpperCase(),
                        appt.getClinic().getSuburb());
            }
            System.out.println("---------------------------------------------------------------------------------");
            System.out.println("[D] View appointment details | [B] Back to My Appointments");
            System.out.print("Enter appointment number to view details or choose option [D,B]: ");

            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("B")) {
                break;
            }

            try {
                int index = Integer.parseInt(input) - 1;
                if (index >= 0 && index < upcomingAppointments.size()) {
                    showAppointmentDetails(upcomingAppointments.get(index));
                } else {
                    System.out.println("Invalid appointment number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number or B.");
            }
        }
    }

    /**
    * Shows previous appointments for the patient.
    *
    * @param patient the patient
    */
    private static void showPreviousAppointments(Patient patient) {
        List<Appointment> previousAppointments = appController.getPreviousAppointments(patient);

        if (previousAppointments.isEmpty()) {
            System.out.println("\n=== Previous Appointments ===");
            System.out.println("You have no previous appointments.");
            System.out.print("Press Enter to continue...");
            scanner.nextLine();
            return;
        }

        while (true) {
            System.out.println("\n=== Previous Appointments ===");
            for (int i = 0; i < previousAppointments.size(); i++) {
                Appointment appt = previousAppointments.get(i);
                System.out.printf("[%d] Clinic: %s | GP: %s\n    Date: %s | Duration: %d minutes\n    Status: %s | Suburb: %s\n",
                        i + 1,
                        appt.getClinic().getName(),
                        appt.getGp().getName(),
                        appt.getFormattedDateTime(),
                        appt.getDurationMinutes(),
                        appt.getStatus().toUpperCase(),
                        appt.getClinic().getSuburb());
            }
            System.out.println("---------------------------------------------------------------------------------");
            System.out.println("[D] View appointment details | [B] Back to My Appointments");
            System.out.print("Enter appointment number to view details or choose option [D,B]: ");

            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("B")) {
                break;
            }

            try {
                int index = Integer.parseInt(input) - 1;
                if (index >= 0 && index < previousAppointments.size()) {
                    showAppointmentDetails(previousAppointments.get(index));
                } else {
                    System.out.println("Invalid appointment number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number or B.");
            }
        }
    }

    /**
    * Shows detailed information about an appointment.
    *
    * @param appointment the appointment to show details for
    */
    private static void showAppointmentDetails(Appointment appointment) {
        System.out.println("\n=== Appointment Details ===");
        System.out.println("Clinic Name: " + appointment.getClinic().getName());
        System.out.println("GP Name: " + appointment.getGp().getName());
        System.out.println("Date & Time: " + appointment.getFormattedDateTime());
        System.out.println("Clinic Suburb: " + appointment.getClinic().getSuburb());
        System.out.println("Reason for Visit: " + appointment.getReason());
        System.out.println("Duration: " + appointment.getDurationMinutes() + " minutes");
        System.out.println("Status: " + appointment.getStatus());
        System.out.println("---------------------------------------------------------------------------------");
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
    * Handles appointment cancellation screen.
    *
    * @param patient the patient requesting cancellation
    */
    private static void cancelAppointmentScreen(Patient patient) {
        List<Appointment> upcomingAppointments = appController.getUpcomingAppointments(patient);

        if (upcomingAppointments.isEmpty()) {
            System.out.println("\n=== Cancel Appointment ===");
            System.out.println("You have no upcoming appointments to cancel.");
            System.out.print("Press Enter to continue...");
            scanner.nextLine();
            return;
        }

        while (true) {
            System.out.println("\n=== Cancel Appointment ===");
            System.out.println("Your upcoming appointments:");
            for (int i = 0; i < upcomingAppointments.size(); i++) {
                Appointment appt = upcomingAppointments.get(i);
                System.out.printf("[%d] Clinic: %s | GP: %s\n    Date: %s | Duration: %d minutes\n    Status: %s | Suburb: %s\n",
                        i + 1,
                        appt.getClinic().getName(),
                        appt.getGp().getName(),
                        appt.getFormattedDateTime(),
                        appt.getDurationMinutes(),
                        appt.getStatus().toUpperCase(),
                        appt.getClinic().getSuburb());
            }
            System.out.println("---------------------------------------------------------------------------------");
            System.out.println("[B] Back to My Appointments");
            System.out.print("Enter appointment number to cancel or B to return: ");

            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("B")) {
                break;
            }

            try {
                int index = Integer.parseInt(input) - 1;
                if (index >= 0 && index < upcomingAppointments.size()) {
                    Appointment selectedAppointment = upcomingAppointments.get(index);
                
                    System.out.print("Are you sure you want to cancel this appointment? (Y/N): ");
                    String confirmation = scanner.nextLine().trim();
                
                    if (confirmation.equalsIgnoreCase("Y")) {
                        CancellationResult result = appController.cancelAppointment(selectedAppointment, patient);
                    
                        if (result.isSuccess()) {
                            System.out.println("\nSUCCESS: " + result.getMessage());
                            if (result.isLateCancellation()) {
                                System.out.println("WARNING: This was a late cancellation. Future booking restrictions may apply.");
                            }
                            System.out.print("Press Enter to continue...");
                            scanner.nextLine();
                            // Refresh the list after cancellation
                            upcomingAppointments = appController.getUpcomingAppointments(patient);
                            if (upcomingAppointments.isEmpty()) {
                                System.out.println("You have no more upcoming appointments to cancel.");
                                break;
                            }
                        } else {
                            System.out.println("\nERROR: " + result.getMessage());
                            System.out.print("Press Enter to continue...");
                            scanner.nextLine();
                        }
                    } else {
                        System.out.println("Cancellation aborted.");
                    }
                } else {
                    System.out.println("Invalid appointment number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number or B.");
            }
        }
    }
}

// Admin dashboard implementation
private static void adminDashboard(Admin admin) {
    while (true) {
        System.out.println("\n=== Administrator Dashboard ===");
        System.out.println("[1] Generate Clinic Report");
        System.out.println("[2] Generate Visit Reason Report");
        System.out.println("[B] Return to Main Menu");
        System.out.print("Please select an option: ");
        
        String choice = scanner.nextLine().trim().toUpperCase();
        
        if (choice.equals("B")) {
            System.out.println("Returning to main menu...");
            break;
        }
        
        // Handle report generation
        if (choice.equals("1") || choice.equals("2")) {
            generateReport(choice);
        } else {
            System.out.println("Invalid selection. Please try again.");
        }
    }
}

/**
 * Generates reports based on user selection
 * @param reportType 1 for Clinic Report, 2 for Reason Report
 */
private static void generateReport(String reportType) {
    try {
        Path csvPath = Paths.get("../data/appointments.csv");
        if (!Files.exists(csvPath)) {
            System.out.println("CSV file path configuration error, current path:" + csvPath.toAbsolutePath());
            return;
        }
        List<Appointment> appointments = new AppointmentRepository(csvPath.toString()).loadAll();
        ReportService service = new ReportService(appointments);

        if (reportType.equals("1")) {
            // Clinic report logic
            System.out.print("Enter Clinic ID: ");
            String clinicId = scanner.nextLine().trim();
            LocalDate start = readDate(scanner, "Start Date (yyyy-MM-dd): ");
            LocalDate end = readDate(scanner, "End Date (yyyy-MM-dd): ");
            
            Report report = service.generateClinicReport(clinicId, start, end);
            CsvExporter.exportClinicReport(report, Paths.get("clinic_report.csv"));
        } else {
            // Reason report logic
            LocalDate start = readDate(scanner, "Start Date (yyyy-MM-dd): ");
            LocalDate end = readDate(scanner, "End Date (yyyy-MM-dd): ");
            
            AppointmentDistributionReport report = service.generateReasonReport(start, end);
            CsvExporter.exportReasonReport(report, Paths.get("reason_report.csv"));
        }
        System.out.println("\nReport generated successfully!");
    } catch (Exception e) {
        System.err.println("Error generating report: " + e.getMessage());
    }
}

// Complete Implementation of Clinic Management
private static void manageClinics() {
    while (true) {
        System.out.println("\n=== Clinic Management ===");
        System.out.println("[1] Add New Clinic");
        System.out.println("[2] Update Services");
        System.out.println("[3] Remove Clinic");
        System.out.println("[B] Back");
        System.out.print("Enter choice: ");
        
        String option = scanner.nextLine().trim().toUpperCase();

        switch (option) {
            case "1":
                System.out.print("Clinic Name: ");
                String name = scanner.nextLine();
                System.out.print("Suburb: ");
                String suburb = scanner.nextLine();
                System.out.print("Services (comma-separated): ");
                String services = scanner.nextLine();
                System.out.print("Operating Hours: ");
                String hours = scanner.nextLine();
                adminManager.addClinic(new Clinic(name, suburb, services, hours));
                System.out.println("Clinic successfully registered");
                break;
            case "2":
                System.out.print("Clinic Name to Update: ");
                String clinicName = scanner.nextLine();
                System.out.print("New Service List: ");
                String newServices = scanner.nextLine();
                System.out.print("Updated Hours: ");
                String newHours = scanner.nextLine();
                adminManager.updateClinic(clinicName, newServices, newHours);
                System.out.println("Clinic details updated");
                break;
            case "3":
                System.out.print("Clinic Name to Remove: ");
                String clinicToRemove = scanner.nextLine();
                adminManager.deleteClinic(clinicToRemove);
                System.out.println(clinicToRemove + " clinic removed");
                break;
            case "B":
                return;
            default:
                System.out.println("Invalid option");
        }
    }
}

// Complete implementation of appointment management
private static void manageAppointments() {
    while (true) {
        System.out.println("\n=== Appointment Operations ===");
        System.out.println("[1] Create New Appointment");
        System.out.println("[2] Cancel Appointment");
        System.out.println("[3] View All Appointments");
        System.out.println("[B] Back");
        System.out.print("Select operation: ");
        
        String choice = scanner.nextLine().trim().toUpperCase();

        switch (choice) {
            case "1":
                System.out.print("Patient Name: ");
                String patient = scanner.nextLine();
                System.out.print("GP Name: ");
                String gpName = scanner.nextLine();
                GP selectedGP = adminManager.findGPByName(gpName);
                if (selectedGP == null) {
                    System.out.println("GP not found");
                    break;
                }
                System.out.print("Appointment Time (YYYY-MM-DDTHH:MM): ");
                LocalDateTime appTime = LocalDateTime.parse(scanner.nextLine());
                appointmentManager.addAppointment(new Appointment(patient, selectedGP, appTime));
                System.out.println("Appointment scheduled");
                break;
            case "2":
                System.out.print("Appointment ID to Cancel: ");
                String appId = scanner.nextLine();
                appointmentManager.cancelAppointment(appId, LocalDateTime.now());
                System.out.println("Appointment cancellation processed");
                break;
            case "3":
                appointmentManager.listAppointments();
                break;
            case "B":
                return;
            default:
                System.out.println("Invalid selection");
        }
    }
}

BufferedReader reader = new BufferedReader(
    new InputStreamReader(
        new FileInputStream("../data/appointments.csv"),
        StandardCharsets.UTF_8  
    )
);
