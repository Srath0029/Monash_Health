// MockDatabase.java
import java.util.*;

public class MockDatabase {
    private static final List<GP> gpList = new ArrayList<>();

    static {
        gpList.add(new GP("Dr Alice", "Clayton Health", "Clayton", 5));
        gpList.add(new GP("Dr Bob", "Caulfield Medical", "Caulfield", 3));
    }

    public static List<GP> getGPsBySuburb(String suburb) {
        List<GP> result = new ArrayList<>();
        for (GP gp : gpList) {
            if (gp.getSuburb().equalsIgnoreCase(suburb)) {
                result.add(gp);
            }
        }
        return result;
    }

    public static GP findGPByName(String name) {
        for (GP gp : gpList) {
            if (gp.getName().equalsIgnoreCase(name)) {
                return gp;
            }
        }
        return null;
    }
}

