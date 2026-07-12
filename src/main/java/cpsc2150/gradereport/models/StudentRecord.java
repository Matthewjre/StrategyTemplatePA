package cpsc2150.gradereport.models;

public record StudentRecord(String studentName, String email, double homeworkAverage,
                            double examAverage, double projectAverage, double pointsEarned,
                            double pointsPossible) {
}
