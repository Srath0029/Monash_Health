import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Controller class for generating various reports related to appointments and clinics.
 */
public class ReportController {
    private List<Clinic> clinics;

    /**
     * Constructs a ReportController with the provided list of clinics.
     *
     * @param clinics the list of clinics to generate reports from
     */
    public ReportController(List<Clinic> clinics) {
        this.clinics = clinics;
    }

    /**
     * Generates a report showing the number of patients handled by each GP within a date range.
     *
     * @param startDate the start date of the report period
     * @param endDate the end date of the report period
     * @return a formatted report string
     */
    public String generateGPPatientReport(LocalDateTime startDate, LocalDateTime endDate) {
        Map<String, GPReportData> gpData = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Clinic clinic : clinics) {
            for (Appointment appt : clinic.getAppointments()) {
                if (appt.getPatient() != null &&
                        !appt.getStartTime().isBefore(startDate) &&
                        !appt.getStartTime().isAfter(endDate) &&
                        ("Attended".equals(appt.getStatus()) || "Booked".equals(appt.getStatus()))) {

                    String gpKey = appt.getGp().getName() + " - " + clinic.getSuburb();
                    GPReportData data = gpData.getOrDefault(gpKey, new GPReportData(appt.getGp().getName(), clinic.getSuburb()));
                    data.incrementPatientCount();
                    data.addReason(appt.getReason());
                    gpData.put(gpKey, data);
                }
            }
        }

        StringBuilder report = new StringBuilder();
        report.append("=== GP Patient Report ===\n");
        report.append("Period: ").append(startDate.format(formatter))
                .append(" to ").append(endDate.format(formatter)).append("\n\n");

        if (gpData.isEmpty()) {
            report.append("No patient data found for the specified period.\n");
        } else {
            for (GPReportData data : gpData.values()) {
                report.append("GP Name: ").append(data.getGpName()).append("\n");
                report.append("Clinic Suburb: ").append(data.getClinicSuburb()).append("\n");
                report.append("Total Patients Attended: ").append(data.getPatientCount()).append("\n");
                report.append("Reasons for Visit: ").append(String.join(", ", data.getReasons())).append("\n");
                report.append("----------------------------------------\n");
            }
        }

        return report.toString();
    }

    /**
     * Generates a report showing the number of patients handled by each clinic within a date range.
     *
     * @param startDate the start date of the report period
     * @param endDate the end date of the report period
     * @param selectedClinic specific clinic to report on, or null for all clinics
     * @return a formatted report string
     */
    public String generateClinicPatientReport(LocalDateTime startDate, LocalDateTime endDate, String selectedClinic) {
        Map<String, ClinicReportData> clinicData = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Clinic clinic : clinics) {
            if (selectedClinic != null && !clinic.getName().equalsIgnoreCase(selectedClinic)) {
                continue;
            }

            ClinicReportData data = new ClinicReportData(clinic.getName());
            Map<String, Integer> gpCounts = new HashMap<>();
            Map<Integer, Integer> hourCounts = new HashMap<>();

            for (Appointment appt : clinic.getAppointments()) {
                if (appt.getPatient() != null &&
                        !appt.getStartTime().isBefore(startDate) &&
                        !appt.getStartTime().isAfter(endDate) &&
                        ("Attended".equals(appt.getStatus()) || "Booked".equals(appt.getStatus()))) {

                    data.incrementPatientCount();
                    data.addReason(appt.getReason());

                    // Count appointments per GP
                    String gpName = appt.getGp().getName();
                    gpCounts.put(gpName, gpCounts.getOrDefault(gpName, 0) + 1);

                    // Count appointments per hour for peak hours analysis
                    int hour = appt.getStartTime().getHour();
                    hourCounts.put(hour, hourCounts.getOrDefault(hour, 0) + 1);
                }
            }

            data.setGpCounts(gpCounts);
            data.setPeakHours(findPeakHours(hourCounts));
            clinicData.put(clinic.getName(), data);
        }

        StringBuilder report = new StringBuilder();
        report.append("=== Clinic Patient Report ===\n");
        report.append("Period: ").append(startDate.format(formatter))
                .append(" to ").append(endDate.format(formatter)).append("\n\n");

        if (clinicData.isEmpty()) {
            report.append("No patient data found for the specified period.\n");
        } else {
            for (ClinicReportData data : clinicData.values()) {
                report.append("Clinic Name: ").append(data.getClinicName()).append("\n");
                report.append("Total Patients Attended: ").append(data.getPatientCount()).append("\n");

                report.append("Appointments per GP:\n");
                for (Map.Entry<String, Integer> entry : data.getGpCounts().entrySet()) {
                    report.append("  - ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
                }

                report.append("Reasons for Visit: ").append(String.join(", ", data.getReasons())).append("\n");
                report.append("Peak Hours: ").append(data.getPeakHours()).append("\n");
                report.append("----------------------------------------\n");
            }
        }

        return report.toString();
    }

    /**
     * Generates a report showing appointment distribution by reason within a date range.
     *
     * @param startDate the start date of the report period
     * @param endDate the end date of the report period
     * @return a formatted report string
     */
    public String generateAppointmentReasonReport(LocalDateTime startDate, LocalDateTime endDate) {
        Map<String, Integer> reasonCounts = new HashMap<>();
        final int[] totalAppointments = {0};
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Clinic clinic : clinics) {
            for (Appointment appt : clinic.getAppointments()) {
                if (appt.getPatient() != null &&
                        !appt.getStartTime().isBefore(startDate) &&
                        !appt.getStartTime().isAfter(endDate) &&
                        ("Attended".equals(appt.getStatus()) || "Booked".equals(appt.getStatus()))) {

                    String reason = appt.getReason();
                    if (reason == null || reason.trim().isEmpty()) {
                        reason = "Other";
                    }
                    reasonCounts.put(reason, reasonCounts.getOrDefault(reason, 0) + 1);
                    totalAppointments[0]++;
                }
            }
        }

        StringBuilder report = new StringBuilder();
        report.append("=== Appointment Distribution by Reason ===\n");
        report.append("Period: ").append(startDate.format(formatter))
                .append(" to ").append(endDate.format(formatter)).append("\n\n");

        if (totalAppointments[0] == 0) {
            report.append("No appointments found for the specified period.\n");
        } else {
            report.append("Total Appointments: ").append(totalAppointments[0]).append("\n\n");
            report.append("Distribution by Reason:\n");

            // Sort by count (descending)
            for (Map.Entry<String, Integer> entry : reasonCounts.entrySet().stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                    .collect(Collectors.toList())) {
                double percentage = (entry.getValue() * 100.0) / totalAppointments[0];
                report.append(String.format("  - %s: %d appointments (%.1f%%)\n",
                        entry.getKey(), entry.getValue(), percentage));
            }
        }

        return report.toString();
    }

    /**
     * Exports a report to CSV format.
     *
     * @param reportContent the report content to export
     * @param filename the filename for the exported file
     * @return true if export was successful, false otherwise
     */
    public boolean exportToCSV(String reportContent, String filename) {
        try (FileWriter writer = new FileWriter(filename + ".csv")) {
            // Convert report content to CSV format
            String[] lines = reportContent.split("\n");
            for (String line : lines) {
                if (line.trim().isEmpty() || line.startsWith("===") || line.startsWith("---")) {
                    continue;
                }
                // Replace colons with commas for CSV format
                String csvLine = line.replace(": ", ",");
                writer.write(csvLine + "\n");
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error exporting to CSV: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exports a report to TXT format.
     *
     * @param reportContent the report content to export
     * @param filename the filename for the exported file
     * @return true if export was successful, false otherwise
     */
    public boolean exportToTXT(String reportContent, String filename) {
        try (FileWriter writer = new FileWriter(filename + ".txt")) {
            writer.write(reportContent);
            return true;
        } catch (IOException e) {
            System.err.println("Error exporting to TXT: " + e.getMessage());
            return false;
        }
    }

    /**
     * Helper method to find peak hours from hour counts.
     *
     * @param hourCounts map of hour to appointment count
     * @return formatted string of peak hours
     */
    private String findPeakHours(Map<Integer, Integer> hourCounts) {
        if (hourCounts.isEmpty()) {
            return "No data available";
        }

        int maxCount = Collections.max(hourCounts.values());
        List<Integer> peakHours = hourCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .sorted()
                .collect(Collectors.toList());

        return peakHours.stream()
                .map(hour -> String.format("%02d:00-%02d:00", hour, hour + 1))
                .collect(Collectors.joining(", "));
    }

    /**
     * Gets a list of all clinic names.
     *
     * @return list of clinic names
     */
    public List<String> getClinicNames() {
        return clinics.stream()
                .map(Clinic::getName)
                .collect(Collectors.toList());
    }

    /**
     * Inner class to hold GP report data.
     */
    private static class GPReportData {
        private String gpName;
        private String clinicSuburb;
        private int patientCount;
        private Set<String> reasons;

        public GPReportData(String gpName, String clinicSuburb) {
            this.gpName = gpName;
            this.clinicSuburb = clinicSuburb;
            this.patientCount = 0;
            this.reasons = new HashSet<>();
        }

        public void incrementPatientCount() { this.patientCount++; }
        public void addReason(String reason) {
            if (reason != null && !reason.trim().isEmpty()) {
                this.reasons.add(reason);
            }
        }

        public String getGpName() { return gpName; }
        public String getClinicSuburb() { return clinicSuburb; }
        public int getPatientCount() { return patientCount; }
        public Set<String> getReasons() { return reasons; }
    }

    /**
     * Inner class to hold clinic report data.
     */
    private static class ClinicReportData {
        private String clinicName;
        private int patientCount;
        private Set<String> reasons;
        private Map<String, Integer> gpCounts;
        private String peakHours;

        public ClinicReportData(String clinicName) {
            this.clinicName = clinicName;
            this.patientCount = 0;
            this.reasons = new HashSet<>();
            this.gpCounts = new HashMap<>();
        }

        public void incrementPatientCount() { this.patientCount++; }
        public void addReason(String reason) {
            if (reason != null && !reason.trim().isEmpty()) {
                this.reasons.add(reason);
            }
        }

        public String getClinicName() { return clinicName; }
        public int getPatientCount() { return patientCount; }
        public Set<String> getReasons() { return reasons; }
        public Map<String, Integer> getGpCounts() { return gpCounts; }
        public void setGpCounts(Map<String, Integer> gpCounts) { this.gpCounts = gpCounts; }
        public String getPeakHours() { return peakHours; }
        public void setPeakHours(String peakHours) { this.peakHours = peakHours; }
    }
}