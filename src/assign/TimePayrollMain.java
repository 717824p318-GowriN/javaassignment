package assign;

public class TimePayrollMain {
    public static void main(String[] args) {
        // Create Projects
        Project p1 = new Project(1, "AI System", "OpenAI", 150.0);
        Project p2 = new Project(2, "Web Portal", "Google", 120.0);

        // Create Employees
        Employee e1 = new Employee(101, "Alice", "Developer", 50.0, "ALICE123BANK");
        Manager m1 = new Manager(201, "Bob", 70.0, "BOB123BANK");

        // Create Timesheet
        Timesheet t1 = new Timesheet(1001, e1.getEmpId(), "2025-09-01");

        // Log Hours
        e1.logHours(t1, p1, "2025-09-01", 8);
        e1.logHours(t1, p2, "2025-09-02", "09:00", "18:00"); // 9 hours

        // Submit Timesheet
        e1.submitTimesheet(t1);

        // Approve Timesheet
        PayrollService ps = new PayrollService();
        ps.approveSheet(m1, t1);

        // Compute Pay & Generate Payslip
        ps.generateSlip(e1, t1);

        // Report
        ps.projectWiseReport(t1);
    }
}
