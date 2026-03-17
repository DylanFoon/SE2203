package SE2203.Assignment1;

import SE2203.Assignment1.views.Assessment;

import java.util.List;

public class GradeCalculator {

    //calculate total weight of marked assessments
    public static double calculateTotalMarkedWeight(List<Assessment> assessments) {
        return assessments.stream()
                .filter(Assessment::getMarked)
                .mapToDouble(Assessment::getWeight)
                .sum();
    }

    //calculate weighted grade so far (only marked assessments)
    public static double calculateWeightedGradeSoFar(List<Assessment> assessments) {
        return assessments.stream()
                .filter(Assessment::getMarked)
                .mapToDouble(a -> (a.getWeight() * a.getMark()) / 100.0)
                .sum();
    }

    //calculate remaining weight to reach 100%
    public static double calculateRemainingWeight(List<Assessment> assessments) {
        return 100.0 - calculateTotalMarkedWeight(assessments);
    }

    //calculate required average on remaining work
    public static double calculateRequiredAverage(List<Assessment> assessments, double targetGrade) {
        double weightedSoFar = calculateWeightedGradeSoFar(assessments);
        double remainingWeight = calculateRemainingWeight(assessments);

        if (remainingWeight <= 0) {
            return 0.0; // No remaining work
        }

        return ((targetGrade - weightedSoFar) / remainingWeight) * 100.0;
    }

    //helper to round to 1 decimal place
    public static double round(double value) {
        return Math.round(value*10.0)/10.0;
    }
}
