package src.entity;

import java.time.LocalDate;
import java.util.Map;

public class AppointmentDistributionReport {
    private LocalDate startDate;
    private LocalDate endDate;
    private Map<String, Double> reasonPercentages;

    public AppointmentDistributionReport(LocalDate startDate,
                                         LocalDate endDate,
                                         Map<String, Double> reasonPercentages) {
        this.startDate         = startDate;
        this.endDate           = endDate;
        this.reasonPercentages = reasonPercentages;
    }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate()   { return endDate; }
    public Map<String, Double> getReasonPercentages() { return reasonPercentages; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder()
            .append("=== Reason Distribution Report ===\n")
            .append("Period: ").append(startDate)
            .append(" ～ ").append(endDate).append("\n")
            .append("Reason, Percentage\n");
        reasonPercentages.forEach((r, pct) ->
            sb.append(String.format("%s, %.2f%%%n", r, pct))
        );
        return sb.toString();
    }
}



