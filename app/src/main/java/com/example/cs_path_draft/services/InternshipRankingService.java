package com.example.cs_path_draft.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import com.example.cs_path_draft.models.MatchResult;
import com.example.cs_path_draft.models.Internship;
import com.example.cs_path_draft.models.Student;

public class InternshipRankingService {

    public static ArrayList<MatchResult> rankEligibleInternships(Student student, ArrayList<Internship> internships) {
        ArrayList<MatchResult> rankedEligibleInternships = new ArrayList<>();

        for (Internship internship : internships) {
            double compatibilityScore = CompatibilityService.calculateCompatibilityScore(student, internship);
            boolean isEligible = EligibilityService.isEligible(student, internship);
            ArrayList<String> eligibilityIssues = EligibilityService.getEligibilityIssue(student, internship);
            ArrayList<String> missingSkills = SkillMatchingService.missingSkills(student, internship);
            ArrayList<String> matchedSkills = SkillMatchingService.matchedSkills(student, internship);

            if (isEligible && compatibilityScore > 0.0) {
                MatchResult matchResultEligible = new MatchResult(internship, compatibilityScore, isEligible, eligibilityIssues, missingSkills, matchedSkills);
                rankedEligibleInternships.add(matchResultEligible);
            }
        }

        Collections.sort(
                rankedEligibleInternships,
                Comparator.comparingDouble(MatchResult::getCompatibilityScore).reversed()
        );

        return rankedEligibleInternships;
    }

    public static ArrayList<MatchResult> rankIneligibleInternships(Student student, ArrayList<Internship> internships) {
        ArrayList<MatchResult> rankedIneligibleInternships = new ArrayList<>();

        for (Internship internship : internships) {
            double compatibilityScore = CompatibilityService.calculateCompatibilityScore(student, internship);
            boolean isEligible = EligibilityService.isEligible(student, internship);
            ArrayList<String> eligibilityIssues = EligibilityService.getEligibilityIssue(student, internship);
            ArrayList<String> missingSkills = SkillMatchingService.missingSkills(student, internship);
            ArrayList<String> matchedSkills = SkillMatchingService.matchedSkills(student, internship);

            if (!isEligible && compatibilityScore > 0.0) {
                MatchResult matchResultIneligible = new MatchResult(internship, compatibilityScore, isEligible, eligibilityIssues, missingSkills, matchedSkills);
                rankedIneligibleInternships.add(matchResultIneligible);
            }
        }

        Collections.sort(
                rankedIneligibleInternships,
                Comparator.comparingDouble(MatchResult::getCompatibilityScore).reversed()
        );

        return rankedIneligibleInternships;
    }
}
