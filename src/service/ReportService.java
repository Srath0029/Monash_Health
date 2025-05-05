package mpms.service;

import mpms.model.*;
import mpms.repository.ClinicRepository;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

public class ReportService {
    // Field declaration alignment
    private List<Appointment> all;
    
    // Constructor spacing
    public ReportService(List<Appointment> allAppointments) {
        this.all = allAppointments;
    }
    
    // Method spacing and parameter alignment
    public Report generateClinicReport(String clinicId,
                                      LocalDate start, 
                                      LocalDate end) 
    {
        List<Appointment> filtered = all.stream()
            .filter(a -> a.getClinicSuburb().equals(
                ClinicRepository.findById(clinicId).getSuburb()))
            .filter(a -> !a.getDate().isBefore(start) 
                && !a.getDate().isAfter(end))
            .collect(Collectors.toList());

        
        rpt.setPeakHours(filtered.stream()
            .collect(Collectors.groupingBy(
                a -> a.getTime().getHour(),
                Collectors.counting()
            ))
            .entrySet().stream()
            .sorted(Map.Entry.<Integer,Long>comparingByValue(
                Comparator.reverseOrder()))
            .limit(3)
            .map(e -> new TimeSlot(e.getKey(), e.getValue().intValue()))
            .collect(Collectors.toList()));
    }

    public AppointmentDistributionReport generateReasonReport(LocalDate start,
                                                              LocalDate end) 
    {
        Map<String, Double> pct = counts.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue() * 100.0 / total  
            ));
        return new AppointmentDistributionReport(start, end, pct);
    }
}




