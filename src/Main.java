import interfaces.ReportAbstractFactory;
import factories.UniversityReportFactory;
import model.Report;
import model.ReportBuilder;
import director.ReportDirector;
import factories.ExamReportFactory;
import factories.AttendanceReportFactory;
public class Main {
    public static void main(String[] args) {
        try {
            demonstrateFactoryMethod();
            demonstrateAbstractFactory();
            demonstrateDirectorPattern();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }

    private static void demonstrateFactoryMethod() {
        System.out.println("=== Factory Method Demo ===");

        try {
            ExamReportFactory examFactory = new ExamReportFactory("Aitbek", "Java Programming", 98.5);
            Report examReport = examFactory.createReport();
            System.out.println(examReport);

            AttendanceReportFactory attendanceFactory = new AttendanceReportFactory("Aitbek", "Java Programming", 3);
            Report attendanceReport = attendanceFactory.createReport();
            System.out.println(attendanceReport);
        } catch (Exception e) {
            System.err.println("Factory method demo failed: " + e.getMessage());
        }
    }

    private static void demonstrateAbstractFactory() {
        System.out.println("\n=== Abstract Factory Demo ===");

        try {
            ReportAbstractFactory universityFactory = new UniversityReportFactory(
                    "Aitbek", "Algorithms", 72.0, 3
            );

            Report examReport = universityFactory.createExamReport();
            Report attendanceReport = universityFactory.createAttendanceReport();
            Report customReport = universityFactory.createCustomReport(
                    "Custom Report", "Excellent performance", 95.0
            );

            System.out.println(examReport);
            System.out.println(attendanceReport);
            System.out.println(customReport);
        } catch (Exception e) {
            System.err.println("Abstract factory demo failed: " + e.getMessage());
        }
    }

    private static void demonstrateDirectorPattern() {
        System.out.println("\n=== Director Pattern Demo ===");

        try {
            ReportBuilder builder = new ReportBuilder();
            ReportDirector director = new ReportDirector();

            Report examReport = director.buildExamReport(builder, "Aitbek", "Algorithms", 72.0);
            Report attendanceReport = director.buildAttendanceReport(builder, "Aitbek", "Software Design", 3);

            System.out.println(examReport);
            System.out.println(attendanceReport);
        } catch (Exception e) {
            System.err.println("Director pattern demo failed: " + e.getMessage());
        }
    }
}