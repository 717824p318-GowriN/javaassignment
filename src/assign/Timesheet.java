package assign;

import java.util.*;

public class Timesheet {
    private int sheetId;
    private int empId;
    private Map<Project, Map<String, Double>> entries;
    private String weekStart;
    private String state;

    public Timesheet(int sheetId, int empId, String weekStart) {
        this.sheetId = sheetId;
        this.empId = empId;
        this.weekStart = weekStart;
        this.state = "Draft";
        this.entries = new HashMap<>();
    }

    public void logHours(Project project, String date, double hours) {
        entries.putIfAbsent(project, new HashMap<>());
        Map<String, Double> dateMap = entries.get(project);
        dateMap.put(date, dateMap.getOrDefault(date, 0.0) + hours);
    }

    public double totalHours() {
        double total = 0;
        for (Map<String, Double> dateMap : entries.values()) {
            for (double h : dateMap.values()) {
                total += h;
            }
        }
        return total;
    }

    public void setState(String newState) {
        this.state = newState;
    }

    public String getState() {
        return state;
    }

    public Map<Project, Map<String, Double>> getEntries() {
        return entries;
    }

    public String getWeekStart() {
        return weekStart;
    }
}
