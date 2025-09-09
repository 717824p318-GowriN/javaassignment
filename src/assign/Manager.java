package assign;
import java.util.*;

public class Manager extends Employee {

    public Manager(int empId, String name, double hourlyRate, String bankAccount) {
        super(empId, name, "Manager", hourlyRate, bankAccount);
    }

    public void approveTimesheet(Timesheet sheet) {
        if (sheet.getState().equals("Submitted")) {
            sheet.setState("Approved");
            System.out.println("Timesheet approved by " + name);
        }
    }

    @Override
    public double computePay(Timesheet sheet) {
        double totalHours = sheet.totalHours();
        double pay = 0.0;
        for (Map.Entry<Project, Map<String, Double>> entry : sheet.getEntries().entrySet()) {
            for (double hours : entry.getValue().values()) {
                if (hours > 8) {
                    pay += 8 * hourlyRate + (hours - 8) * hourlyRate * 1.5; // overtime
                } else {
                    pay += hours * hourlyRate;
                }
            }
        }
        return pay;
    }
}
