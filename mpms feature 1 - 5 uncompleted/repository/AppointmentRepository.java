// src/main/java/mpms/repository/AppointmentRepository.java
package repository;

import entity.Appointment;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositoryclass: Load all Appointments from any CSV path
 */
public class AppointmentRepository {
    private final Path csvPath;
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-M-d");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("H:mm");

    /**
     * @param csvPath Full or relative path to the CSV file
     */
    public AppointmentRepository(String csvPath) {
        this.csvPath = Paths.get(csvPath);
    }

    /**
     * Reads CSV (with header), parses each row intoan Appointment object
     * CSV columns must be:
     * AppointmentID,PatientID,GPName,ClinicSuburb,Date,Time,Duration,Reason,Status
     */
    public List<Appointment> loadAll() throws IOException {
        if (!Files.exists(csvPath)) {
            throw new IOException("Can not find: " + csvPath.toAbsolutePath());
        }

        List<Appointment> list = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(csvPath)) {
            // Skip header
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",", -1);
                Appointment appt = new Appointment(
                    cols[0],                       // AppointmentID
                    cols[1],                       // PatientID
                    cols[2],                       // GPName
                    LocalDate.parse(cols[4], DATE_FMT),  // Date (yyyy-MM-dd)
                    LocalTime.parse(cols[5], TIME_FMT),  // Time (HH:mm)
                    cols[3],                       // ClinicSuburb
                    Integer.parseInt(cols[6]),     // Duration
                    cols[7],                       // Reason
                    cols[8],                       // Status
                    0f                             // Penalty simplified to 0
                );
                list.add(appt);
            }
        }

        return list;
    }
}
