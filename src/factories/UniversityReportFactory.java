package factories;

import interfaces.ReportAbstractFactory;
import model.Report;

public class UniversityReportFactory implements ReportAbstractFactory {
    private final String studentName;
    private final String courseName;
    private final double grade;
    private final int missedClasses;

    public UniversityReportFactory(String studentName, String courseName, double grade, int missedClasses) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.grade = grade;
        this.missedClasses = missedClasses;
    }

    @Override
    public Report createExamReport() {
        ExamReportFactory factory = new ExamReportFactory(studentName, courseName, grade);
        return factory.createReport();
    }

    @Override
    public Report createAttendanceReport() {
        AttendanceReportFactory factory = new AttendanceReportFactory(studentName, courseName, missedClasses);
        return factory.createReport();
    }

    @Override
    public Report createCustomReport(String title, String comments, double grade) {
        try {
            return new model.ReportBuilder()
                    .setTitle(title)
                    .setStudentName(studentName)
                    .setCourseName(courseName)
                    .setGrade(grade)
                    .setComments(comments)
                    .build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new ReportCreationException("Failed to create custom report: " + e.getMessage(), e);
        }
    }
}