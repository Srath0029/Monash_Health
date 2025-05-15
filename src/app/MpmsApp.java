package app;

import model.Appointment;
import model.Report;
import model.AppointmentDistributionReport;
import repository.AppointmentRepository;
import service.ReportService;
import util.CsvExporter;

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

/**
 * Application entry point: command-line interface supporting Feature 4.2 & 4.3.
 */
public class MpmsApp {
    // Supports both yyyy-M-d and yyyy-MM-dd formats
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-M-d");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Path csvPath = locateAppointmentsCsv();
        if (csvPath == null) {
            System.err.println(" Could not find appointments.csv. Please ensure it exists in D:\\Assessment\\5136\\git\\project\\src\\data or any subdirectory.");
            sc.close();
            return;
        }
        System.out.println(" Using CSV: " + csvPath.toAbsolutePath());

        List<Appointment> all;
        try {
            all = new AppointmentRepository(csvPath.toString()).loadAll();
        } catch (IOException e) {
            System.err.println(" Failed to load appointment data: " + e.getMessage());
            sc.close();
            return;
        }

        ReportService service = new ReportService(all);

        System.out.println("\nPlease select the report type:");
        System.out.println("1) Clinic Report (according to clinic statistics)");
        System.out.println("2) Reason Report (distribution by reason for visit)");
        System.out.print("Enter number: ");
        String choice = sc.nextLine().trim();

        try {
            if ("1".equals(choice)) {
                System.out.print("Clinic ID: ");
                String clinicId = sc.nextLine().trim();

                LocalDate start = readDate(sc, "Start Date (yyyy-MM-dd): ");
                LocalDate end   = readDate(sc, "End Date (yyyy-MM-dd): ");

                Report rpt = service.generateClinicReport(clinicId, start, end);
                System.out.println("\n" + rpt);

                CsvExporter.exportClinicReport(rpt, Paths.get("clinic_report.csv"));
                System.out.println(" clinic_report.csv has been generated.");

            } else if ("2".equals(choice)) {
                LocalDate start = readDate(sc, "Start Date (yyyy-MM-dd): ");
                LocalDate end   = readDate(sc, "End Date (yyyy-MM-dd): ");

                AppointmentDistributionReport dr = service.generateReasonReport(start, end);
                System.out.println("\n" + dr);

                CsvExporter.exportReasonReport(dr, Paths.get("reason_report.csv"));
                System.out.println(" reason_report.csv has been generated.");

            } else {
                System.out.println("Invalid option. Exiting.");
            }
        } catch (Exception e) {
            System.err.println(" Report generation error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    /**
     * Reads a date string from the user, replaces '/' with '-', and parses it.
     */
    private static LocalDate readDate(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim().replace('/', '-');
            try {
                return LocalDate.parse(input, DATE_FMT);
            } catch (DateTimeParseException ex) {
                System.err.println("Invalid date format. Please use yyyy-MM-dd or yyyy-M-d, e.g., 2025-1-15.");
            }
        }
    }

    /**
     * Locates the appointments.csv file in default or project directories.
     */
    private static Path locateAppointmentsCsv() {
        Path winDefault = Paths.get(
            "D:", "Assessment", "5136", "git", "project", 
            "src", "data", "appointments.csv");
        if (Files.exists(winDefault)) return winDefault;

        Path projectData = Paths.get("src", "data", "appointments.csv");
        if (Files.exists(projectData)) return projectData;

        try (Stream<Path> stream = Files.walk(Paths.get("src"))) {
            Optional<Path> found = stream
                .filter(p -> p.getFileName().toString().equalsIgnoreCase("appointments.csv"))
                .findFirst();
            return found.orElse(null);
        } catch (IOException e) {
            return null;
        }
    }
}
