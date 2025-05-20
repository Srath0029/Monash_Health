package service;

import entity.*;
import java.nio.file.Path;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.util.Map;

/**
 * CSV output tools
 */
public class CsvExporter {

    public static void exportClinicReport(Report rpt, Path outFile) throws Exception {
        try (BufferedWriter bw = Files.newBufferedWriter(outFile)) {
            bw.write("Suburb,StartDate,EndDate,TotalPatients,TotalAppointments"); bw.newLine();
            bw.write(String.join(",",
                rpt.getClinicSuburb(),
                rpt.getStartDate().toString(),
                rpt.getEndDate().toString(),
                String.valueOf(rpt.getNumberOfPatients()),
                String.valueOf(rpt.getNumberOfAppointments())
            ));
            bw.newLine();
            bw.write("Hour,Count"); bw.newLine();
            for (TimeSlot ts : rpt.getPeakHours()) {
                bw.write(String.format("%02d,%d", ts.getHour(), ts.getCount()));
                bw.newLine();
            }
        }
    }

    public static void exportReasonReport(AppointmentDistributionReport dr, Path outFile) throws Exception {
        try (BufferedWriter bw = Files.newBufferedWriter(outFile)) {
            bw.write("Reason,Percentage"); bw.newLine();
            for (Map.Entry<String, Double> e : dr.getReasonPercentages().entrySet()) {
                bw.write(String.format("%s,%.2f%%", e.getKey(), e.getValue()));
                bw.newLine();
            }
        }
    }
}
