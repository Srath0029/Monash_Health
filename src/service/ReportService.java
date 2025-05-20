package src.service;

import src.entity.Appointment;
import src.entity.Report;
import src.entity.AppointmentDistributionReport;
import src.entity.TimeSlot;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * ReportService: implements Feature 4.2 (ClinicReport) and Feature 4.3 (ReasonReport)
 */
public class ReportService {
    private final List<Appointment> appointments;

    public ReportService(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    /**
     * Feature 4.2: generate clinic report by suburb (clinicId is suburb name)
     */
    public Report generateClinicReport(String clinicSuburb,
                                       LocalDate startDate,
                                       LocalDate endDate) {
        // filter by suburb and date range
        List<Appointment> filtered = appointments.stream()
            .filter(a -> a.getClinicSuburb().equalsIgnoreCase(clinicSuburb))
            .filter(a -> !a.getDate().isBefore(startDate) && !a.getDate().isAfter(endDate))
            .collect(Collectors.toList());

        int totalAppointments = filtered.size();
        int totalPatients = (int) filtered.stream()
            .map(Appointment::getPatientId)
            .distinct()
            .count();

        // compute top 3 peak hours
        List<TimeSlot> peakHours = filtered.stream()
            .collect(Collectors.groupingBy(
                a -> a.getTime().getHour(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<Integer,Long>comparingByValue(Comparator.reverseOrder()))
            .limit(3)
            .map(e -> new TimeSlot(e.getKey(), e.getValue().intValue()))
            .collect(Collectors.toList());

        // construct report
        Report rpt = new Report();
        rpt.setReportType("ClinicReport");
        rpt.setClinicSuburb(clinicSuburb);
        rpt.setStartDate(startDate);
        rpt.setEndDate(endDate);
        rpt.setNumberOfAppointments(totalAppointments);
        rpt.setNumberOfPatients(totalPatients);
        rpt.setPeakHours(peakHours);
        return rpt;
    }

    /**
     * Feature 4.3: generate reason distribution report
     */
    public AppointmentDistributionReport generateReasonReport(LocalDate startDate,
                                                              LocalDate endDate) {
        List<Appointment> filtered = appointments.stream()
            .filter(a -> !a.getDate().isBefore(startDate) && !a.getDate().isAfter(endDate))
            .collect(Collectors.toList());
        int total = filtered.size();

        Map<String, Long> counts = filtered.stream()
            .collect(Collectors.groupingBy(Appointment::getReason, Collectors.counting()));

        Map<String, Double> percentages = new LinkedHashMap<>();
        counts.forEach((reason, cnt) ->
            percentages.put(reason, cnt * 100.0 / total)
        );

        return new AppointmentDistributionReport(startDate, endDate, percentages);
    }
}
