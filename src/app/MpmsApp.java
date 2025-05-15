package mpms.app;

import mpms.model.*;
import mpms.repository.AppointmentRepository;
import mpms.service.ReportService;
import mpms.util.CsvExporter;

import java.time.LocalDate;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

/**
 * 应用入口：基于命令行交互，支持 Feature 4.2 & 4.3
 */
public class MpmsApp {
    public static void main(String[] args) throws Exception {
        List<Appointment> all = new AppointmentRepository().loadAll();
        ReportService service = new ReportService(all);
        Scanner sc = new Scanner(System.in);

        System.out.println("请选择报表类型：1=ClinicReport  2=ReasonReport");
        int choice = sc.nextInt();
        System.out.print("Start Date (yyyy-MM-dd): ");
        LocalDate start = LocalDate.parse(sc.next());
        System.out.print("End   Date (yyyy-MM-dd): ");
        LocalDate end   = LocalDate.parse(sc.next());

        if (choice == 1) {
            System.out.print("Clinic ID: ");
            String cid = sc.next();
            Report rpt = service.generateClinicReport(cid, start, end);
            System.out.println(rpt);
            CsvExporter.exportClinicReport(rpt, Paths.get("clinic_report.csv"));
            System.out.println("已导出 clinic_report.csv");
        } else {
            AppointmentDistributionReport dr = service.generateReasonReport(start, end);
            System.out.println(dr);
            CsvExporter.exportReasonReport(dr, Paths.get("reason_report.csv"));
            System.out.println("已导出 reason_report.csv");
        }
        sc.close();
    }
}
