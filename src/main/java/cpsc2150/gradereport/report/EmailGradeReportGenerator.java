package cpsc2150.gradereport.report;

import cpsc2150.gradereport.grading.IGradingStrategy;
import cpsc2150.gradereport.models.StudentRecord;

public class EmailGradeReportGenerator extends AbsGradeReportGenerator {

    public EmailGradeReportGenerator(IGradingStrategy gradingStrategy) {
        super(gradingStrategy);
    }

    @Override
    protected String formatReport(StudentRecord record, double numericGrade, String letterGrade) {
        return """
                Hello %s,
                
                Your final numeric grade is %.2f.
                Your final letter grade is %s.
                
                Please contact your instructor if you have questions.
                """.formatted(record.studentName(), numericGrade, letterGrade);
    }

    @Override
    protected void deliverReport(StudentRecord record, String report) {
        System.out.println("Sending email to " + record.email());

        System.out.println(report);
    }
}