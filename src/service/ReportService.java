package mpms.service;

import mpms.model.*;
import mpms.repository.ClinicRepository;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

public class ReportService {
    private List<Appointment> all;

    public ReportService(List<Appointment> allAppointments) {
        this.all = allAppointments;
    }

    // Feature 4.2
    public Report generateClinicReport(String clinicId,
                                       LocalDate start, LocalDate end) {
        List<Appointment> filtered = all.stream()
            .filter(a -> a.getClinicSuburb().equals(ClinicRepository.findById(clinicId).getSuburb()))
            .filter(a -> !a.getDate().isBefore(start) && !a.getDate().isAfter(end))
            .collect(Collectors.toList());

        Report rpt = new Report();
        rpt.setReportType(\"ClinicReport\");
        rpt.setStartDate(start);
        rpt.setEndDate(end);
        rpt.setClinicSuburb(ClinicRepository.findById(clinicId).getSuburb());
        rpt.setNumberOfPatients(filtered.size());
        rpt.setNumberOfAppointments(filtered.size());
        rpt.setPeakHours(filtered.stream()
            .collect(Collectors.groupingBy(a -> a.getTime().getHour(),
                                           Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<Integer,Long>comparingByValue(Comparator.reverseOrder()))
            .limit(3)
            .map(e -> new TimeSlot(e.getKey(), e.getValue().intValue()))
            .collect(Collectors.toList()));
        return rpt;
    }

    // Feature 4.3
    public AppointmentDistributionReport generateReasonReport(LocalDate start,
                                                              LocalDate end) {
        List<Appointment> filtered = all.stream()
            .filter(a -> !a.getDate().isBefore(start) && !a.getDate().isAfter(end))
            .collect(Collectors.toList());
        int total = filtered.size();
        Map<String, Long> counts = filtered.stream()
            .collect(Collectors.groupingBy(Appointment::getReason,
                                           Collectors.counting()));
        Map<String, Double> pct = counts.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue() * 100.0 / total
            ));
        return new AppointmentDistributionReport(start, end, pct);
    }
}




