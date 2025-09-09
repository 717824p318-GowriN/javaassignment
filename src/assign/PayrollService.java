package assign;
import java.util.*;
public class PayrollService {

    public void approveSheet(Manager manager, Timesheet sheet) {
        manager.approveTimesheet(sheet);
    }

    public double computePay(Employee emp, Timesheet sheet) {
        return emp.computePay(sheet);
    }

    public void generateSlip(Employee emp, Timesheet sheet) {
        emp.generateSlip(sheet);
    }

    public void projectWiseReport(Timesheet sheet) {
        System.out.println("Project-wise Hours Report for Week: " + sheet.getWeekStart());
        for (Map.Entry<Project, Map<String, Double>> entry : sheet.getEntries().entrySet()) {
            double total = 0;
            for (double h : entry.getValue().values()) {
                total += h;
            }
            System.out.println("Project: " + entry.getKey().getName() + " | Hours: " + total);
        }
    }
}
