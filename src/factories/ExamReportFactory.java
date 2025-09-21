package factories;

import interfaces.ReportFactory;
import model.Report;
import model.ReportBuilder;

public class ExamReportFactory implements ReportFactory {
    private final String studentName;
    private final String courseName;
    private final double grade;

    public ExamReportFactory(String studentName, String courseName, double grade) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.grade = grade;
    }

    @Override
    public Report createReport() {
        try {
            return new ReportBuilder()
                    .setTitle("Exam Report")
                    .setStudentName(studentName)
                    .setCourseName(courseName)
                    .setGrade(grade)
                    .setComments(grade >= 50 ? "Passed" : "Failed")
                    .build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new ReportCreationException("Failed to create exam report: " + e.getMessage(), e);
        }
    }
}