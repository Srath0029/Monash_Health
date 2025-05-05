package mpms.model;

import mpms.repository.AppointmentRepository;
import mpms.service.ReportService;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.io.IOException;

public class Report {
    // Field declarations alignment
    private String reportType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String clinicSuburb;
    private int numberOfPatients;
    private int numberOfAppointments;
    private List<TimeSlot> peakHours;
    private float reasonPercent;

    public Report() {}

    // Getter/setter alignment
    public String getReportType() { 
        return reportType; 
    }
    
    public void setReportType(String reportType) { 
        this.reportType = reportType; 
    }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getClinicSuburb() { return clinicSuburb; }
    public void setClinicSuburb(String clinicSuburb) { this.clinicSuburb = clinicSuburb; }
    public int getNumberOfPatients() { return numberOfPatients; }
    public void setNumberOfPatients(int numberOfPatients) { this.numberOfPatients = numberOfPatients; }
    public int getNumberOfAppointments() { return numberOfAppointments; }
    public void setNumberOfAppointments(int numberOfAppointments) { this.numberOfAppointments = numberOfAppointments; }
    public List<TimeSlot> getPeakHours() { return peakHours; }
    public void setPeakHours(List<TimeSlot> peakHours) { this.peakHours = peakHours; }
    public float getReasonPercent() { return reasonPercent; }
    public void setReasonPercent(float reasonPercent) { this.reasonPercent = reasonPercent; }

    /**
     * Calls ReportService to populate fields based on reportType
     * @param clinicId Only used when reportType="ClinicReport"
     */
    public void generate(String clinicId) {
        try {
            AppointmentRepository repo = new AppointmentRepository();
            List<Appointment> all = repo.loadAll();
            ReportService service = new ReportService(all);

            if ("ClinicReport".equals(reportType)) {
                Report r = service.generateClinicReport(clinicId, startDate, endDate);
                this.clinicSuburb         = r.getClinicSuburb();
                this.numberOfPatients     = r.getNumberOfPatients();
                this.numberOfAppointments = r.getNumberOfAppointments();
                this.peakHours            = r.getPeakHours();
            } else if ("ReasonReport".equals(reportType)) {
                AppointmentDistributionReport dr = service.generateReasonReport(startDate, endDate);
                Map<String, Double> m = dr.getReasonPercentages();
                this.reasonPercent = (float) m.values().stream()
                    .mapToDouble(Double::doubleValue).max().orElse(0.0);
            }
        } catch (IOException e) {
            throw new RuntimeException("Report generation failed", e);
        }
    }

    @Override
    public String toString() {
        if ("ClinicReport".equals(reportType)) {
            return String.format(
                "=== Clinic Report ===%n" +
                "Suburb: %s%n" +
                "Period: %s ～ %s%n" +
                "Total Patients: %d%n" +
                "Total Appointments: %d%n" +
                "Peak Hours: %s%n",
                clinicSuburb, startDate, endDate,
                numberOfPatients, numberOfAppointments, peakHours
            );
        } else {
            return String.format(
                "=== Reason Distribution Report ===%n" +
                "Period: %s ～ %s%n" +
                "Top Reason Percentage: %.2f%%%n",
                startDate, endDate, reasonPercent
            );
        }
    }
}





