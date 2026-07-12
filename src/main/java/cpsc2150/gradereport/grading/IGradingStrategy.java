package cpsc2150.gradereport.grading;

import cpsc2150.gradereport.models.StudentRecord;

@FunctionalInterface
public interface IGradingStrategy {
    double calculateFinalGrade(StudentRecord aRecord);
}
