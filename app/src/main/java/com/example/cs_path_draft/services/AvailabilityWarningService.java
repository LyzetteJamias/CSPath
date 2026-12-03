package com.example.cs_path_draft.services;

import com.example.cs_path_draft.models.Student;
import com.example.cs_path_draft.models.Internship;

public class AvailabilityWarningService {

    public static String getWarning(
            Student student,
            Internship internship) {

        int availableMonths = student.getAvailableMonths();
        int requiredMonths = internship.getDuration();

        if (availableMonths < requiredMonths) {

            return "⚠ Availability Warning\n\n" +
                    "You indicated " + availableMonths +
                    " month(s) of availability, but this " +
                    "internship lasts " + requiredMonths +
                    " month(s).\n\n" +
                    "Consider reviewing your schedule or " +
                    "confirming flexible arrangements " +
                    "with the internship provider.\n\n";
        }

        return null;
    }
}
