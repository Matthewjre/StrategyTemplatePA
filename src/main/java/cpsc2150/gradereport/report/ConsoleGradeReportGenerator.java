package cpsc2150.gradereport.report;

import cpsc2150.gradereport.grading.IGradingStrategy;
import cpsc2150.gradereport.models.StudentRecord;

public class ConsoleGradeReportGenerator extends AbsGradeReportGenerator {

    public ConsoleGradeReportGenerator(IGradingStrategy gradingStrategy) {
        super(gradingStrategy);
    }

    @Override
    protected String formatReport(StudentRecord record, double numericGrade, String letterGrade) {
        return """
                Grade Report
                Student: %s
                Numeric Grade: %.2f
                Letter Grade: %s
                """.formatted(record.studentName(), numericGrade, letterGrade);
    }

    @Override
    protected void deliverReport(StudentRecord record, String report) {
        System.out.println(report);
    }
}