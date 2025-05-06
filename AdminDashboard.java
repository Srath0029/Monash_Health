// AdminDashboard.java
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;


public class AdminDashboard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppointmentManager manager = new AppointmentManager();

        System.out.println("== GP Appointment Management ==");
        System.out.print("Enter clinic suburb: ");
        String suburb = scanner.nextLine();

        manager.displayGPsBySuburb(suburb);

        System.out.print("Enter GP name to update capacity: ");
        String gpName = scanner.nextLine();
        System.out.print("Enter new capacity: ");
        int newCap = scanner.nextInt();

        boolean success = manager.updateGPCapacity(gpName, newCap);
        if (success) {
            System.out.println(" Appointment slots updated.");
        } else {
            System.out.println(" Failed to update slots. Please check GP name or capacity.");
        }

        scanner.close();
    }
}
