package cpsc2150.gradereport.report;

import cpsc2150.gradereport.grading.IGradingStrategy;
import cpsc2150.gradereport.models.StudentRecord;

public abstract class AbsGradeReportGenerator {

    private final IGradingStrategy gradingStrategy;

    protected AbsGradeReportGenerator(IGradingStrategy gradingStrategy) {
        this.gradingStrategy = gradingStrategy;
    }

    public final void generateReport(StudentRecord record) {
        validate(record);

        double numericGrade =
                gradingStrategy.calculateFinalGrade(record);

        String letterGrade =
                determineLetterGrade(numericGrade);

        String report =
                formatReport(record, numericGrade, letterGrade);

        deliverReport(record, report);
    }

    protected void validate(StudentRecord record) {
        if (record == null) {
            throw new IllegalArgumentException(
                    "Student record cannot be null."
            );
        }

        if (record.studentName() == null
                || record.studentName().isBlank()) {
            throw new IllegalArgumentException(
                    "Student name is required."
            );
        }
    }

    protected String determineLetterGrade(double grade) {
        if (grade >= 90.0) {
            return "A";
        } else if (grade >= 80.0) {
            return "B";
        } else if (grade >= 70.0) {
            return "C";
        } else if (grade >= 60.0) {
            return "D";
        }

        return "F";
    }

    protected abstract String formatReport(
            StudentRecord record,
            double numericGrade,
            String letterGrade
    );

    protected abstract void deliverReport(
            StudentRecord record,
            String report
    );
}