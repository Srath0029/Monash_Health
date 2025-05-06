// AppointmentManager.java
import java.util.List;
import java.util.ArrayList;
public class AppointmentManager {



    public boolean updateGPCapacity(String gpName, int newCapacity) {
        GP gp = MockDatabase.findGPByName(gpName);
        if (gp != null && newCapacity >= 0) {
            gp.setCapacity(newCapacity);
            return true;
        }
        return false;
    }

    public void displayGPsBySuburb(String suburb) {
        List<GP> gpList = MockDatabase.getGPsBySuburb(suburb);
        if (gpList.isEmpty()) {
            System.out.println("No GPs found in " + suburb);
        } else {
            for (GP gp : gpList) {
                System.out.println(gp);
            }
        }
    }
}
