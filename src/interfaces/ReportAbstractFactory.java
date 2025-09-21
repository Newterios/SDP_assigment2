package interfaces;

import model.Report;

public interface ReportAbstractFactory {
    Report createExamReport();
    Report createAttendanceReport();
    Report createCustomReport(String title, String comments, double grade);
}