package mpms.util;

import mpms.model.Report;
import mpms.model.AppointmentDistributionReport;
import mpms.model.TimeSlot;
import java.io.*;
import java.nio.file.*;
import java.util.List;
import java.util.Map;

public class CsvExporter {

    public static void exportClinicReport(Report rpt, Path outFile) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(outFile)) {
            
            bw.write("Suburb,StartDate,EndDate,TotalPatients");
            bw.newLine();
            
         
            bw.write(String.join(",",
                rpt.getClinicSuburb(),
                rpt.getStartDate().toString(),
                rpt.getEndDate().toString(),
                String.valueOf(rpt.getNumberOfPatients())
            ));
            bw.newLine();
            
            
            bw.write("Hour,Count");
            bw.newLine();
            for (TimeSlot ts : rpt.getPeakHours()) {
                bw.write(String.format("%02d,%d",
                    ts.getHour(),
                    ts.getCount()));
                bw.newLine();
            }
        }
    }

    public static void exportReasonReport(AppointmentDistributionReport rpt, 
                                         Path outFile) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(outFile)) {
            bw.write("Reason,Percentage");
            bw.newLine();
            for (Map.Entry<String, Double> e : rpt.getReasonPercentages().entrySet()) {
                
                bw.write(String.format("\"%s\"," + String.format("\"%.2f\"", e.getValue()))); bw.newLine();
            }
        }
    }
}




