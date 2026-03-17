package SE2203.Assignment1;

import SE2203.Assignment1.views.Assessment;

import java.util.ArrayList;
import java.util.List;

public class CoursePlannerService {
    private List<Assessment> assessments = new ArrayList<>();

    public List<Assessment> getAllAssessments() {
        return assessments;
    }

    public void addAssessment(Assessment assessment) {
        assessments.add(assessment);
    }

    public void updateAssessment(Assessment oldAssessment, Assessment newAssessment) {
        int index = assessments.indexOf(oldAssessment);
        if (index >= 0) {
            assessments.set(index, newAssessment);
        }
    }

    public void deleteAssessment(Assessment assessment) {
        assessments.remove(assessment);
    }

    public boolean isNameUnique(String name, Assessment currentAssessment) {
        return assessments.stream()
                .filter(a -> a != currentAssessment)
                .noneMatch(a -> a.getName().equals(name));
    }
}