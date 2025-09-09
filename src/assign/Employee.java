package assign;

import java.util.*;

public class Employee {
    protected int empId;
    protected String name;
    protected String role;
    protected double hourlyRate;
    protected String bankAccount;
    protected List<Timesheet> timesheets;

    public Employee(int empId, String name, String role, double hourlyRate, String bankAccount) {
        this.empId = empId;
        this.name = name;
        this.role = role;
        this.hourlyRate = hourlyRate;
        this.bankAccount = bankAccount;
        this.timesheets = new ArrayList<>();
    }

    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public double getHourlyRate() { return hourlyRate; }

    public void logHours(Timesheet sheet, Project project, String date, double hours) {
        sheet.logHours(project, date, hours);
    }

    // Overloaded method
    public void logHours(Timesheet sheet, Project project, String date, String startTime, String endTime) {
        double hours = computeHoursFromTime(startTime, endTime);
        sheet.logHours(project, date, hours);
    }

    private double computeHoursFromTime(String start, String end) {
        String[] startParts = start.split(":");
        String[] endParts = end.split(":");
        int startMin = Integer.parseInt(startParts[0]) * 60 + Integer.parseInt(startParts[1]);
        int endMin = Integer.parseInt(endParts[0]) * 60 + Integer.parseInt(endParts[1]);
        return (endMin - startMin) / 60.0;
    }

    public void submitTimesheet(Timesheet sheet) {
        sheet.setState("Submitted");
        timesheets.add(sheet);
    }

    public double computePay(Timesheet sheet) {
        return sheet.totalHours() * hourlyRate;
    }

    public void generateSlip(Timesheet sheet) {
        System.out.println("Payslip for " + name);
        System.out.println("Total Hours: " + sheet.totalHours());
        System.out.println("Pay: $" + computePay(sheet));
        System.out.println("Bank Account: " + bankAccount);
        System.out.println("----------------------------------");
    }
}
