
package com.example.cs_path_draft.services;

import java.util.ArrayList;

import com.example.cs_path_draft.models.Internship;
import com.example.cs_path_draft.models.Student;

public class EligibilityService {
    public static boolean isEligible(Student student, Internship internship) {
        return student.getYearLevel() >= internship.getMinYearLevel();
    }

    public static ArrayList<String> getEligibilityIssue(Student student, Internship internship) {
        ArrayList<String> issues = new ArrayList<>();

        if (student.getYearLevel() < internship.getMinYearLevel()) {
            issues.add("Student's year level is below the minimum required for this internship.");
        }

        return issues;
    }
}
