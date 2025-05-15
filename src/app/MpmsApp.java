// src/main/java/mpms/app/MpmsApp.java
package app;

import model.Appointment;
import model.Report;
import model.AppointmentDistributionReport;
import repository.AppointmentRepository;
import service.ReportService;
import util.CsvExporter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Stream;

/**
 * 应用入口：命令行交互，自动定位 CSV，支持 Feature 4.2 & 4.3
 */
public class MpmsApp {
    private static final DateTimeFormatter INPUT_DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Path csvPath = locateAppointmentsCsv();
        if (csvPath == null) {
            System.err.println("❌ 未能在默认路径或项目中找到 appointments.csv");
            sc.close();
            return;
        }
        System.out.println("🔍 使用 CSV 文件: " + csvPath.toAbsolutePath());

        List<Appointment> all;
        try {
            all = new AppointmentRepository(csvPath.toString()).loadAll();
        } catch (Exception e) {
            System.err.println("❌ 加载预约数据失败: " + e.getMessage());
            sc.close();
            return;
        }

        ReportService service = new ReportService(all);

        System.out.println("\n请选择报表类型：");
        System.out.println("1) Clinic Report（按诊所统计）");
        System.out.println("2) Reason Report（按就诊原因分布）");
        System.out.print("输入编号: ");
        String choice = sc.nextLine().trim();

        try {
            if ("1".equals(choice)) {
                System.out.print("Clinic ID: ");
                String clinicId = sc.nextLine().trim();

                System.out.print("Start Date (yyyy-MM-dd): ");
                LocalDate start = LocalDate.parse(sc.nextLine().trim(), INPUT_DATE_FMT);
                System.out.print("End   Date (yyyy-MM-dd): ");
                LocalDate end   = LocalDate.parse(sc.nextLine().trim(), INPUT_DATE_FMT);

                Report rpt = service.generateClinicReport(clinicId, start, end);
                System.out.println("\n" + rpt);

                CsvExporter.exportClinicReport(rpt, Paths.get("clinic_report.csv"));
                System.out.println("✔ 已生成 clinic_report.csv");

            } else if ("2".equals(choice)) {
                System.out.print("Start Date (yyyy-MM-dd): ");
                LocalDate start = LocalDate.parse(sc.nextLine().trim(), INPUT_DATE_FMT);
                System.out.print("End   Date (yyyy-MM-dd): ");
                LocalDate end   = LocalDate.parse(sc.nextLine().trim(), INPUT_DATE_FMT);

                AppointmentDistributionReport dr = service.generateReasonReport(start, end);
                System.out.println("\n" + dr);

                CsvExporter.exportReasonReport(dr, Paths.get("reason_report.csv"));
                System.out.println("✔ 已生成 reason_report.csv");

            } else {
                System.out.println("无效选项，程序退出。");
            }
        } catch (Exception e) {
            System.err.println("❌ 报表生成出错: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    private static Path locateAppointmentsCsv() {
        // Windows 默认路径
        Path winDefault = Paths.get("D:", "Assessment", "5136", "git", "project", "src", "data", "appointments.csv");
        if (Files.exists(winDefault)) return winDefault;

        // 项目 data/
        Path projectData = Paths.get("data", "appointments.csv");
        if (Files.exists(projectData)) return projectData;

        // 递归查找
        try (Stream<Path> stream = Files.walk(Paths.get("."))) {
            Optional<Path> found = stream
                .filter(p -> p.getFileName().toString().equalsIgnoreCase("appointments.csv"))
                .findFirst();
            return found.orElse(null);
        } catch (Exception e) {
            return null;
        }
    }
}
