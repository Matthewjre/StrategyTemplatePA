package cpsc2150.gradereport;

import cpsc2150.gradereport.grading.IGradingStrategy;
import cpsc2150.gradereport.models.StudentRecord;
import cpsc2150.gradereport.report.AbsGradeReportGenerator;
import cpsc2150.gradereport.report.ConsoleGradeReportGenerator;

public class ClientCode {

    static void main(String[] args) {

        IGradingStrategy WeighedGradingStrategy = aRecord -> aRecord.homeworkAverage() * 0.30 + aRecord.examAverage() * 0.50 +
                aRecord.projectAverage() * 0.20;

        IGradingStrategy PointsGradingStrategy = aRecord -> aRecord.pointsEarned() / aRecord.pointsPossible() * 100.0;

        IGradingStrategy PassFailGradingStrategy = aRecord -> {
            double average = aRecord.examAverage();
            if (average >= 70.0)
                return 100.0;
            return 0.0;
        };

        //We can define code for an "evil strategy" that always fails the student no matter what. What would that look like?

        StudentRecord student = new StudentRecord("Matthew Re", "mjre@clemson.edu",
                88.0, 76.0, 94.0, 842.0, 1000.0);


        AbsGradeReportGenerator generator = new ConsoleGradeReportGenerator(WeighedGradingStrategy);

        generator.generateReport(student);
    }
}