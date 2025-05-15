package mpms.service;

import mpms.model.Appointment;
import mpms.model.Report;
import mpms.model.AppointmentDistributionReport;
import mpms.model.TimeSlot;
import mpms.repository.ClinicRepository;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 报表服务：实现 Feature 4.2（按诊所统计）和 Feature 4.3（按就诊原因分布）
 */
public class ReportService {
    private final List<Appointment> appointments;

    public ReportService(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    /**
     * Feature 4.2：按诊所统计患者数与预约数，计算高峰时段
     * @param clinicId   诊所标识（ID）
     * @param startDate  查询开始日期
     * @param endDate    查询结束日期
     * @return 填充完毕的 Report 对象
     */
    public Report generateClinicReport(String clinicId,
                                       LocalDate startDate,
                                       LocalDate endDate) {
        // 1) 根据 clinicId 获取诊所郊区
        String suburb = ClinicRepository.findById(clinicId).getSuburb();
        
        // 2) 过滤指定诊所和日期范围的预约记录
        List<Appointment> filtered = appointments.stream()
            .filter(a -> a.getClinicSuburb().equalsIgnoreCase(suburb))
            .filter(a -> !a.getDate().isBefore(startDate) && !a.getDate().isAfter(endDate))
            .collect(Collectors.toList());

        // 3) 统计总预约数和唯一患者数
        int totalAppointments = filtered.size();
        int totalPatients = (int) filtered.stream()
            .map(Appointment::getPatientId)
            .distinct()
            .count();

        // 4) 计算前 3 高峰时段（按小时聚合）
        List<TimeSlot> peakHours = filtered.stream()
            .collect(Collectors.groupingBy(a -> a.getTime().getHour(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<Integer, Long>comparingByValue(Comparator.reverseOrder()))
            .limit(3)
            .map(e -> new TimeSlot(e.getKey(), e.getValue().intValue()))
            .collect(Collectors.toList());

        // 5) 封装并返回 Report
        Report rpt = new Report();
        rpt.setReportType("ClinicReport");
        rpt.setClinicSuburb(suburb);
        rpt.setStartDate(startDate);
        rpt.setEndDate(endDate);
        rpt.setNumberOfAppointments(totalAppointments);
        rpt.setNumberOfPatients(totalPatients);
        rpt.setPeakHours(peakHours);
        return rpt;
    }

    /**
     * Feature 4.3：按就诊原因分布统计百分比
     * @param startDate  查询开始日期
     * @param endDate    查询结束日期
     * @return 包含 reason→percentage 映射的 AppointmentDistributionReport
     */
    public AppointmentDistributionReport generateReasonReport(LocalDate startDate,
                                                              LocalDate endDate) {
        // 1) 过滤指定日期范围的预约记录
        List<Appointment> filtered = appointments.stream()
            .filter(a -> !a.getDate().isBefore(startDate) && !a.getDate().isAfter(endDate))
            .collect(Collectors.toList());
        int total = filtered.size();

        // 2) 按 reason 聚合计数
        Map<String, Long> counts = filtered.stream()
            .collect(Collectors.groupingBy(Appointment::getReason, Collectors.counting()));

        // 3) 计算占比并保持插入顺序
        Map<String, Double> percentages = new LinkedHashMap<>();
        counts.forEach((reason, cnt) ->
            percentages.put(reason, cnt * 100.0 / total)
        );

        // 4) 返回报表对象
        return new AppointmentDistributionReport(startDate, endDate, percentages);
    }
}
