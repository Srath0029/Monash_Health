package mpms.repository;

import mpms.model.Clinic;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ClinicRepository {
    private static final Path DATA = Paths.get("data/clinics.csv");
    private static final Map<String, Clinic> CACHE = new HashMap<>();

    static {
        try (BufferedReader br = Files.newBufferedReader(DATA)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] c = line.split(\",\");
                CACHE.put(c[0], new Clinic(c[1], c[2], List.of(\"General\",\"Vaccination\"), \"9am-5pm\"));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static Clinic findById(String id) {
        return CACHE.get(id);
    }
}
