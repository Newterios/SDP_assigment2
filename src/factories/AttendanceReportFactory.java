package factories;

import interfaces.ReportFactory;
import model.Report;
import model.ReportBuilder;

public class AttendanceReportFactory implements ReportFactory {
    private final String studentName;
    private final String courseName;
    private final int missedClasses;

    public AttendanceReportFactory(String studentName, String courseName, int missedClasses) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.missedClasses = missedClasses;
    }

    @Override
    public Report createReport() {
        try {
            return new ReportBuilder()
                    .setTitle("Attendance Report")
                    .setStudentName(studentName)
                    .setCourseName(courseName)
                    .setComments("Missed classes: " + missedClasses)
                    .build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new ReportCreationException("Failed to create attendance report: " + e.getMessage(), e);
        }
    }
}