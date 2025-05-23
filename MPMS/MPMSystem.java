import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MPMSystem {
    private static List<Clinic> clinics = ListOfClinics.createClinics();
    private static AuthController authController = new AuthController();
    private static ApplicationController appController   = new ApplicationController(clinics);
    private static ReportController      reportController = new ReportController    (clinics);
    private static AdminController       adminController  = new AdminController     (clinics);
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Main method.
     * @param args command line arguments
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
                adminDashboard((Admin) user);
                break;
            } else if (user instanceof Patient) {
                patientDashboard((Patient) user);
                break;
            } else {
                System.out.println("Unknown user type.\n");
                break;
            }
        }
    }

    /**
     * Show the admin dashboard screen.
     * @param admin admin user
     */
    private static void adminDashboard(Admin admin) {
        while (true) {
            System.out.println("=================================================");
            System.out.println("Administrator Dashboard");
            System.out.println("=================================================");
            System.out.println("[1] Status Dashboard (Reports)");
            System.out.println("[2] Administrative Management");
            System.out.println("[3] Cancel Patient Appointments");
            System.out.println("[B] Logout");
            System.out.print("\nEnter your choice [1-3] or B to logout: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                System.out.println("Logging out...\n");
                break;
            }

            switch (choice) {
                case "1":
                    statusDashboard();
                    break;
                case "2":
                    administrativeManagement();
                    break;
                case "3":
                    cancelPatientAppointments();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-3 or B.\n");
            }
        }
    }

    /**
     * Show the status dashboard for reports.
     */
    private static void statusDashboard() {
        while (true) {
            System.out.println("=================================================");
            System.out.println("Status Dashboard - Reports");
            System.out.println("=================================================");
            System.out.println("[1] GP Patient Report");
            System.out.println("[2] Clinic Patient Report");
            System.out.println("[3] Appointment Reason Distribution Report");
            System.out.println("[B] Back to Admin Dashboard");
            System.out.print("\nEnter your choice [1-3] or B: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                break;
            }

            switch (choice) {
                case "1":
                    generateGPPatientReport();
                    break;
                case "2":
                    generateClinicPatientReport();
                    break;
                case "3":
                    generateAppointmentReasonReport();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-3 or B.\n");
            }
        }
    }

    /**
     * Generate GP patient report.
     */
    private static void generateGPPatientReport() {
        System.out.println("\n=== GP Patient Report ===");
        LocalDateTime[] dateRange = getDateRange();
        if (dateRange == null) return;

        String report = reportController.generateGPPatientReport(dateRange[0], dateRange[1]);
        System.out.println("\n" + report);

        offerExport(report, "GP_Patient_Report_" + getCurrentTimestamp());
    }

    /**
     * Generate clinic patient report.
     */
    private static void generateClinicPatientReport() {
        System.out.println("\n=== Clinic Patient Report ===");
        LocalDateTime[] dateRange = getDateRange();
        if (dateRange == null) return;

        // Option to select specific clinic
        System.out.print("Enter specific clinic name (or press Enter for all clinics): ");
        String clinicName = scanner.nextLine().trim();
        if (clinicName.isEmpty()) {
            clinicName = null;
        }

        String report = reportController.generateClinicPatientReport(dateRange[0], dateRange[1], clinicName);
        System.out.println("\n" + report);

        offerExport(report, "Clinic_Patient_Report_" + getCurrentTimestamp());
    }

    /**
     * Generate appointment reason distribution report.
     */
    private static void generateAppointmentReasonReport() {
        System.out.println("\n=== Appointment Reason Distribution Report ===");
        LocalDateTime[] dateRange = getDateRange();
        if (dateRange == null) return;

        String report = reportController.generateAppointmentReasonReport(dateRange[0], dateRange[1]);
        System.out.println("\n" + report);

        offerExport(report, "Appointment_Reason_Report_" + getCurrentTimestamp());
    }

    /**
     * Get date range from user input.
     * @return array of start and end dates, or null if cancelled
     */
    private static LocalDateTime[] getDateRange() {
        try {
            System.out.print("Enter start date (dd/MM/yyyy): ");
            String startDateStr = scanner.nextLine().trim();
            if (startDateStr.equalsIgnoreCase("B")) return null;

            System.out.print("Enter end date (dd/MM/yyyy): ");
            String endDateStr = scanner.nextLine().trim();
            if (endDateStr.equalsIgnoreCase("B")) return null;

            LocalDateTime startDate = LocalDateTime.parse(startDateStr + " 00:00",
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            LocalDateTime endDate = LocalDateTime.parse(endDateStr + " 23:59",
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            if (startDate.isAfter(endDate)) {
                System.out.println("Start date cannot be after end date.");
                return null;
            }

            return new LocalDateTime[]{startDate, endDate};
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use dd/MM/yyyy.");
            return null;
        }
    }

    /**
     * Offer export options for reports.
     * @param reportContent the report content
     * @param baseFilename the base filename
     */
    private static void offerExport(String reportContent, String baseFilename) {
        System.out.println("\nWould you like to export this report?");
        System.out.println("[1] Export to CSV");
        System.out.println("[2] Export to TXT");
        System.out.println("[3] No export");
        System.out.print("Enter your choice [1-3]: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                if (reportController.exportToCSV(reportContent, baseFilename)) {
                    System.out.println("Report exported to " + baseFilename + ".csv");
                } else {
                    System.out.println("Failed to export report to CSV.");
                }
                break;
            case "2":
                if (reportController.exportToTXT(reportContent, baseFilename)) {
                    System.out.println("Report exported to " + baseFilename + ".txt");
                } else {
                    System.out.println("Failed to export report to TXT.");
                }
                break;
            case "3":
                break;
            default:
                System.out.println("Invalid choice.");
        }

        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Administrative management menu.
     */
    private static void administrativeManagement() {
        while (true) {
            System.out.println("=================================================");
            System.out.println("Administrative Management");
            System.out.println("=================================================");
            System.out.println("[1] Clinic Management");
            System.out.println("[2] GP Management");
            System.out.println("[3] Appointment Slot Management");
            System.out.println("[4] View Availability Statistics");
            System.out.println("[B] Back to Admin Dashboard");
            System.out.print("\nEnter your choice [1-4] or B: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                break;
            }

            switch (choice) {
                case "1":
                    clinicManagement();
                    break;
                case "2":
                    gpManagement();
                    break;
                case "3":
                    appointmentSlotManagement();
                    break;
                case "4":
                    viewAvailabilityStatistics();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-4 or B.\n");
            }
        }
    }

    /**
     * Clinic management submenu.
     */
    private static void clinicManagement() {
        while (true) {
            System.out.println("\n=== Clinic Management ===");
            System.out.println("[1] View All Clinics");
            System.out.println("[2] Create New Clinic");
            System.out.println("[3] Update Clinic Details");
            System.out.println("[4] Delete Clinic");
            System.out.println("[B] Back");
            System.out.print("Enter your choice [1-4] or B: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                break;
            }

            switch (choice) {
                case "1":
                    viewAllClinics();
                    break;
                case "2":
                    createNewClinic();
                    break;
                case "3":
                    updateClinicDetails();
                    break;
                case "4":
                    deleteClinic();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    /**
     * View all clinics.
     */
    private static void viewAllClinics() {
        List<Clinic> clinics = adminController.getAllClinics();
        System.out.println("\n=== All Clinics ===");
        for (int i = 0; i < clinics.size(); i++) {
            Clinic clinic = clinics.get(i);
            System.out.printf("[%d] %s\n", i + 1, clinic.toString());
            System.out.printf("    Services: %s\n", clinic.getAvailableServices());
            System.out.printf("    Hours: %s\n", clinic.getOperatingHours());
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Create a new clinic.
     */
    private static void createNewClinic() {
        System.out.print("Enter clinic name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter suburb: ");
        String suburb = scanner.nextLine().trim();
        System.out.print("Enter available services: ");
        String services = scanner.nextLine().trim();
        System.out.print("Enter operating hours: ");
        String hours = scanner.nextLine().trim();

        Clinic newClinic = adminController.createClinic(name, suburb);
        if (!services.isEmpty()) {
            newClinic.setAvailableServices(services);
        }
        if (!hours.isEmpty()) {
            newClinic.setOperatingHours(hours);
        }

        System.out.println("Clinic created successfully: " + newClinic.toString());
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Update clinic details.
     */
    private static void updateClinicDetails() {
        List<Clinic> clinics = adminController.getAllClinics();
        if (clinics.isEmpty()) {
            System.out.println("No clinics available.");
            return;
        }

        System.out.println("Select clinic to update:");
        for (int i = 0; i < clinics.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, clinics.get(i).toString());
        }

        try {
            System.out.print("Enter clinic number: ");
            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (index >= 0 && index < clinics.size()) {
                Clinic clinic = clinics.get(index);
                System.out.print("Enter new name (current: " + clinic.getName() + "): ");
                String newName = scanner.nextLine().trim();
                if (newName.isEmpty()) newName = clinic.getName();

                System.out.print("Enter new suburb (current: " + clinic.getSuburb() + "): ");
                String newSuburb = scanner.nextLine().trim();
                if (newSuburb.isEmpty()) newSuburb = clinic.getSuburb();

                System.out.print("Enter new services (current: " + clinic.getAvailableServices() + "): ");
                String newServices = scanner.nextLine().trim();
                if (newServices.isEmpty()) newServices = clinic.getAvailableServices();

                System.out.print("Enter new operating hours (current: " + clinic.getOperatingHours() + "): ");
                String newHours = scanner.nextLine().trim();
                if (newHours.isEmpty()) newHours = clinic.getOperatingHours();

                // Update basic info
                if (adminController.updateClinic(clinic, newName, newSuburb)) {
                    // Update additional details
                    clinic.setAvailableServices(newServices);
                    clinic.setOperatingHours(newHours);
                    System.out.println("Clinic updated successfully.");
                } else {
                    System.out.println("Failed to update clinic.");
                }
            } else {
                System.out.println("Invalid clinic number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Delete a clinic.
     */
    private static void deleteClinic() {
        List<Clinic> clinics = adminController.getAllClinics();
        if (clinics.isEmpty()) {
            System.out.println("No clinics available.");
            return;
        }

        System.out.println("Select clinic to delete:");
        for (int i = 0; i < clinics.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, clinics.get(i).toString());
        }

        try {
            System.out.print("Enter clinic number: ");
            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (index >= 0 && index < clinics.size()) {
                Clinic clinic = clinics.get(index);
                System.out.print("Are you sure you want to delete " + clinic.getName() + "? (Y/N): ");
                String confirm = scanner.nextLine().trim();

                if (confirm.equalsIgnoreCase("Y")) {
                    if (adminController.deleteClinic(clinic)) {
                        System.out.println("Clinic deleted successfully.");
                    } else {
                        System.out.println("Cannot delete clinic. It may have future appointments.");
                    }
                } else {
                    System.out.println("Deletion cancelled.");
                }
            } else {
                System.out.println("Invalid clinic number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * GP management submenu.
     */
    private static void gpManagement() {
        while (true) {
            System.out.println("\n=== GP Management ===");
            System.out.println("[1] View All GPs");
            System.out.println("[2] Create New GP");
            System.out.println("[3] Update GP Details");
            System.out.println("[4] Delete GP");
            System.out.println("[5] Assign GP to Clinic");
            System.out.println("[B] Back");
            System.out.print("Enter your choice [1-5] or B: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("B")) {
                break;
            }

            switch (choice) {
                case "1":
                    viewAllGPs();
                    break;
                case "2":
                    createNewGP();
                    break;
                case "3":
                    updateGPDetails();
                    break;
                case "4":
                    deleteGP();
                    break;
                case "5":
                    assignGPToClinic();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    /**
     * View all GPs.
     */
    private static void viewAllGPs() {
        List<GP> gps = adminController.getAllGPs();
        System.out.println("\n=== All GPs ===");
        for (int i = 0; i < gps.size(); i++) {
            GP gp = gps.get(i);
            System.out.printf("[%d] %s\n", i + 1, gp.toString());
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Create a new GP.
     */
    private static void createNewGP() {
        System.out.print("Enter GP name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter GP email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter specialisation: ");
        String specialisation = scanner.nextLine().trim();
        System.out.print("Enter availability (e.g., Monday-Friday): ");
        String availability = scanner.nextLine().trim();

        GP newGP = adminController.createGP(name, email, specialisation, availability);
        System.out.println("GP created successfully: " + newGP.toString());
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Update GP details.
     */
    private static void updateGPDetails() {
        List<GP> gps = adminController.getAllGPs();
        if (gps.isEmpty()) {
            System.out.println("No GPs available.");
            return;
        }

        System.out.println("Select GP to update:");
        for (int i = 0; i < gps.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, gps.get(i).toString());
        }

        try {
            System.out.print("Enter GP number: ");
            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (index >= 0 && index < gps.size()) {
                GP gp = gps.get(index);
                System.out.print("Enter new name (current: " + gp.getName() + "): ");
                String newName = scanner.nextLine().trim();
                if (newName.isEmpty()) newName = gp.getName();

                System.out.print("Enter new email (current: " + gp.getEmail() + "): ");
                String newEmail = scanner.nextLine().trim();
                if (newEmail.isEmpty()) newEmail = gp.getEmail();

                System.out.print("Enter new specialisation (current: " + gp.getSpecialisation() + "): ");
                String newSpecialisation = scanner.nextLine().trim();
                if (newSpecialisation.isEmpty()) newSpecialisation = gp.getSpecialisation();

                System.out.print("Enter new availability (current: " + gp.getAvailability() + "): ");
                String newAvailability = scanner.nextLine().trim();
                if (newAvailability.isEmpty()) newAvailability = gp.getAvailability();

                if (adminController.updateGP(gp, newName, newEmail, newSpecialisation, newAvailability)) {
                    System.out.println("GP updated successfully.");
                } else {
                    System.out.println("Failed to update GP.");
                }
            } else {
                System.out.println("Invalid GP number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Delete a GP.
     */
    private static void deleteGP() {
        List<GP> gps = adminController.getAllGPs();
        if (gps.isEmpty()) {
            System.out.println("No GPs available.");
            return;
        }

        System.out.println("Select GP to delete:");
        for (int i = 0; i < gps.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, gps.get(i).toString());
        }

        try {
            System.out.print("Enter GP number: ");
            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (index >= 0 && index < gps.size()) {
                GP gp = gps.get(index);
                System.out.print("Are you sure you want to delete " + gp.getName() + "? (Y/N): ");
                String confirm = scanner.nextLine().trim();

                if (confirm.equalsIgnoreCase("Y")) {
                    if (adminController.deleteGP(gp)) {
                        System.out.println("GP deleted successfully.");
                    } else {
                        System.out.println("Cannot delete GP. They may have future appointments.");
                    }
                } else {
                    System.out.println("Deletion cancelled.");
                }
            } else {
                System.out.println("Invalid GP number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Assign GP to clinic.
     */
    private static void assignGPToClinic() {
        List<GP> gps = adminController.getAllGPs();
        List<Clinic> clinics = adminController.getAllClinics();

        if (gps.isEmpty() || clinics.isEmpty()) {
            System.out.println("No GPs or clinics available.");
            return;
        }

        System.out.println("Select GP:");
        for (int i = 0; i < gps.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, gps.get(i).getName());
        }

        try {
            System.out.print("Enter GP number: ");
            int gpIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (gpIndex < 0 || gpIndex >= gps.size()) {
                System.out.println("Invalid GP number.");
                return;
            }

            System.out.println("Select Clinic:");
            for (int i = 0; i < clinics.size(); i++) {
                System.out.printf("[%d] %s\n", i + 1, clinics.get(i).getName());
            }

            System.out.print("Enter clinic number: ");
            int clinicIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (clinicIndex < 0 || clinicIndex >= clinics.size()) {
                System.out.println("Invalid clinic number.");
                return;
            }

            GP selectedGP = gps.get(gpIndex);
            Clinic selectedClinic = clinics.get(clinicIndex);

            // Get date range and time slots
            LocalDateTime[] dateRange = getDateRange();
            if (dateRange == null) return;

            System.out.print("Enter start hour (0-23): ");
            int startHour = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter end hour (0-23): ");
            int endHour = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter appointment duration in minutes (15, 25, 40, 60): ");
            int duration = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter default reason for appointments: ");
            String reason = scanner.nextLine().trim();

            int slotsCreated = adminController.assignGPToClinic(selectedGP, selectedClinic,
                    dateRange[0], dateRange[1], startHour, endHour, duration, reason);

            System.out.println("Successfully created " + slotsCreated + " appointment slots.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Appointment slot management.
     */
    private static void appointmentSlotManagement() {
        System.out.println("\n=== Appointment Slot Management ===");
        System.out.println("This feature allows updating appointment durations for available slots.");

        List<Clinic> clinics = adminController.getAllClinics();
        if (clinics.isEmpty()) {
            System.out.println("No clinics available.");
            return;
        }

        System.out.println("Select Clinic:");
        for (int i = 0; i < clinics.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, clinics.get(i).getName());
        }

        try {
            System.out.print("Enter clinic number: ");
            int clinicIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (clinicIndex < 0 || clinicIndex >= clinics.size()) {
                System.out.println("Invalid clinic number.");
                return;
            }

            Clinic selectedClinic = clinics.get(clinicIndex);
            List<GP> gpsAtClinic = adminController.getGPsAtClinic(selectedClinic);

            if (gpsAtClinic.isEmpty()) {
                System.out.println("No GPs assigned to this clinic.");
                return;
            }

            System.out.println("Select GP:");
            for (int i = 0; i < gpsAtClinic.size(); i++) {
                System.out.printf("[%d] %s\n", i + 1, gpsAtClinic.get(i).getName());
            }

            System.out.print("Enter GP number: ");
            int gpIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (gpIndex < 0 || gpIndex >= gpsAtClinic.size()) {
                System.out.println("Invalid GP number.");
                return;
            }

            GP selectedGP = gpsAtClinic.get(gpIndex);

            System.out.print("Enter date to update slots (dd/MM/yyyy): ");
            String dateStr = scanner.nextLine().trim();
            LocalDateTime date = LocalDateTime.parse(dateStr + " 00:00",
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            System.out.print("Enter new duration in minutes (15, 25, 40, 60): ");
            int newDuration = Integer.parseInt(scanner.nextLine().trim());

            int updated = adminController.updateAppointmentSlots(selectedClinic, selectedGP, date, newDuration);
            System.out.println("Updated " + updated + " appointment slots.");

        } catch (NumberFormatException | DateTimeParseException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * View availability statistics.
     */
    private static void viewAvailabilityStatistics() {
        List<Clinic> clinics = adminController.getAllClinics();
        if (clinics.isEmpty()) {
            System.out.println("No clinics available.");
            return;
        }

        System.out.println("Select Clinic:");
        for (int i = 0; i < clinics.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, clinics.get(i).getName());
        }

        try {
            System.out.print("Enter clinic number: ");
            int clinicIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (clinicIndex < 0 || clinicIndex >= clinics.size()) {
                System.out.println("Invalid clinic number.");
                return;
            }

            Clinic selectedClinic = clinics.get(clinicIndex);
            LocalDateTime[] dateRange = getDateRange();
            if (dateRange == null) return;

            AdminController.AvailabilityStats stats = adminController.getAvailabilityStats(
                    selectedClinic, dateRange[0], dateRange[1]);

            System.out.println("\n=== Availability Statistics ===");
            System.out.println("Clinic: " + selectedClinic.getName());
            System.out.println("Period: " + dateRange[0].format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                    " to " + dateRange[1].format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            System.out.println(stats.toString());

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Cancel patient appointments.
     */
    private static void cancelPatientAppointments() {
        System.out.println("\n=== Cancel Patient Appointments ===");

        List<Clinic> clinics = adminController.getAllClinics();
        if (clinics.isEmpty()) {
            System.out.println("No clinics available.");
            return;
        }

        System.out.println("Select Clinic:");
        for (int i = 0; i < clinics.size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, clinics.get(i).getName());
        }

        try {
            System.out.print("Enter clinic number: ");
            int clinicIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (clinicIndex < 0 || clinicIndex >= clinics.size()) {
                System.out.println("Invalid clinic number.");
                return;
            }

            Clinic selectedClinic = clinics.get(clinicIndex);
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime endDate = now.plusDays(30); // Show appointments for next 30 days

            List<Appointment> futureAppointments = adminController.getClinicAppointments(
                            selectedClinic, now, endDate).stream()
                    .filter(appt -> appt.getPatient() != null &&
                            "Booked".equals(appt.getStatus()))
                    .collect(java.util.stream.Collectors.toList());

            if (futureAppointments.isEmpty()) {
                System.out.println("No booked appointments found for this clinic.");
                return;
            }

            System.out.println("Booked Appointments:");
            for (int i = 0; i < futureAppointments.size(); i++) {
                Appointment appt = futureAppointments.get(i);
                System.out.printf("[%d] Patient: %s %s | GP: %s | Date: %s\n",
                        i + 1,
                        appt.getPatient().getFirstName(),
                        appt.getPatient().getLastName(),
                        appt.getGp().getName(),
                        appt.getFormattedDateTime());
            }

            System.out.print("Enter appointment number to cancel: ");
            int apptIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (apptIndex < 0 || apptIndex >= futureAppointments.size()) {
                System.out.println("Invalid appointment number.");
                return;
            }

            Appointment selectedAppointment = futureAppointments.get(apptIndex);
            System.out.print("Enter reason for cancellation: ");
            String reason = scanner.nextLine().trim();

            System.out.print("Are you sure you want to cancel this appointment? (Y/N): ");
            String confirm = scanner.nextLine().trim();

            if (confirm.equalsIgnoreCase("Y")) {
                if (adminController.cancelPatientAppointment(selectedAppointment, reason)) {
                    System.out.println("Appointment cancelled successfully.");
                    System.out.println("Patient " + selectedAppointment.getPatient().getEmail() +
                            " should be notified of the cancellation.");
                } else {
                    System.out.println("Failed to cancel appointment.");
                }
            } else {
                System.out.println("Cancellation aborted.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Get current timestamp for file naming.
     * @return formatted timestamp string
     */
    private static String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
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
    private static void appointmentBooking(Patient patient) {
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
     * @return boolean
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
            while (true) {
                String input = scanner.nextLine().trim();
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