package mpms.repository;

import mpms.model.Appointment;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class AppointmentRepository {
    // 原路径定义
    private static final String CSV_PATH = "data/appointments.csv";
    
    // 修改为绝对路径引用方式
    private static final String CSV_PATH = "src/data/appointments.csv";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");
    
    public List<Appointment> loadAll() throws Exception {
        List<Appointment> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(new File(System.getProperty("user.dir"), CSV_PATH)))) {
            String line = br.readLine();  // 
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",", -1);
                // AppointmentID,PatientID,GPName,ClinicSuburb,Date,Time,Duration,Reason,Status
                String appointmentId = cols[0];
                String patientId     = cols[1];
                String gpName        = cols[2];
                String clinicSuburb  = cols[3];
                LocalDate date       = LocalDate.parse(cols[4], DATE_FMT);
                LocalTime time       = LocalTime.parse(cols[5], TIME_FMT);
                int duration         = Integer.parseInt(cols[6]);
                String reason        = cols[7];
                String status        = cols[8];
                float penalty        = 0f; // 

                list.add(new Appointment(
                    appointmentId,
                    patientId,
                    gpName,
                    date,
                    time,
                    clinicSuburb,
                    duration,
                    reason,
                    status,
                    penalty
                ));
            }
        }
        return list;
    }
}
