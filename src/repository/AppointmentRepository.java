package mpms.repository;

import mpms.model.Appointment;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class AppointmentRepository {
    private static final Path DATA = Paths.get("data/appointments.csv");

    public List<Appointment> loadAll() throws IOException {
        List<Appointment> list = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(DATA)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                list.add(new Appointment(
                    cols[2],
                    LocalDate.parse(cols[0]),
                    LocalTime.parse(cols[1]),
                    cols[4],
                    "Booked",  // Fixed quote alignment
                    0.0f
                ));
            }
        }
        return list;
    }
}
