package director;

import factories.ExamReportFactory;
import factories.AttendanceReportFactory;
import interfaces.ReportFactory;
import model.Report;
import model.ReportBuilder;

public class ReportDirector {
    public Report buildExamReport(ReportBuilder builder, String student, String course, double grade) {
        try {
            ReportFactory factory = new ExamReportFactory(student, course, grade);
            return factory.createReport();
        } catch (Exception e) {
            System.err.println("Error creating exam report: " + e.getMessage());
            return buildFallbackReport("Exam Report", student, course, grade, "Error creating report");
        }
    }

    public Report buildAttendanceReport(ReportBuilder builder, String student, String course, int missedClasses) {
        try {
            ReportFactory factory = new AttendanceReportFactory(student, course, missedClasses);
            return factory.createReport();
        } catch (Exception e) {
            System.err.println("Error creating attendance report: " + e.getMessage());
            return buildFallbackReport("Attendance Report", student, course, 0, "Error creating report");
        }
    }

    private Report buildFallbackReport(String title, String student, String course, double grade, String comments) {
        try {
            return new ReportBuilder()
                    .setTitle(title)
                    .setStudentName(student)
                    .setCourseName(course)
                    .setGrade(grade)
                    .setComments(comments)
                    .build();
        } catch (Exception e) {
            return new Report("Error", "Error", "Error", 0, "Failed to create any report");
        }
    }
}