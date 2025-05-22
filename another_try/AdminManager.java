

import java.util.*;

public class AdminManager {
    private List<GP> gpList = new ArrayList<>();
    private List<Clinic> clinicList = new ArrayList<>();

    public void addGP(GP gp) {
        gpList.add(gp);
        System.out.println("✅ GP added.");
    }

    public void deleteGP(String name) {
        gpList.removeIf(g -> g.getName().equalsIgnoreCase(name));
        System.out.println("✅ GP deleted (if existed).");
    }

    public void updateGPCapacity(String name, int cap) {
        for (GP g : gpList) {
            if (g.getName().equalsIgnoreCase(name)) {
                g.setSlotCapacity(cap);
                System.out.println("✅ Capacity updated.");
                return;
            }
        }
        System.out.println("❌ GP not found.");
    }

    public GP findGPByName(String name) {
        for (GP g : gpList) {
            if (g.getName().equalsIgnoreCase(name)) return g;
        }
        return null;
    }

    public void listGPsBySuburb(String suburb) {
        for (GP g : gpList) {
            for (String clinic : g.getClinics()) {
                if (clinic.toLowerCase().contains(suburb.toLowerCase())) {
                    System.out.println(g);
                    break;
                }
            }
        }
    }

    public void addClinic(Clinic c) {
        clinicList.add(c);
        System.out.println("✅ Clinic added.");
    }

    public void updateClinic(String name, String newServices, String newHours) {
        for (Clinic c : clinicList) {
            if (c.getName().equalsIgnoreCase(name)) {
                c.setServices(newServices);
                c.setHours(newHours);
                System.out.println("✅ Clinic updated.");
                return;
            }
        }
        System.out.println("❌ Clinic not found.");
    }

    public void deleteClinic(String name) {
        clinicList.removeIf(c -> c.getName().equalsIgnoreCase(name));
        System.out.println("✅ Clinic deleted (if existed).");
    }

    public void listClinics() {
        for (Clinic c : clinicList) System.out.println(c);
    }

    public static String generatePatientId() {
        return "PT-" + System.currentTimeMillis() + "-" + (new Random().nextInt(9000) + 1000);
    }
}


