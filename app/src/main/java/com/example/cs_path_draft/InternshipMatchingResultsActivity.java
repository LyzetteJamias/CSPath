
package com.example.cs_path_draft;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs_path_draft.models.Internship;
import com.example.cs_path_draft.models.MatchResult;
import com.example.cs_path_draft.models.Roadmap;
import com.example.cs_path_draft.models.Student;
import com.example.cs_path_draft.modes.InternshipMatchingMode;
import com.example.cs_path_draft.repositories.InternshipRepository;
import com.example.cs_path_draft.services.AvailabilityWarningService;
import com.example.cs_path_draft.services.LearningMapService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class InternshipMatchingResultsActivity
        extends AppCompatActivity {

    private RecyclerView rvSkillRoadmaps;
    private TextView tvNoSkillRoadmaps;
    private Button btnCareerRoadmap;
    private TextView tvDurationWarning;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_internship_matching_results
        );

        // ======================================
        // BACK BUTTON
        // ======================================

        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        // ======================================
        // HOME BUTTON
        // ======================================

        Button btnHome = findViewById(R.id.btnHome);

        btnHome.setOnClickListener(v -> {

            Intent intent = new Intent(
                    InternshipMatchingResultsActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
        });

        // ======================================
        // STEP 1: RECEIVE STUDENT PROFILE
        // ======================================

        Intent input = getIntent();

        String name =
                input.getStringExtra("STUDENT_NAME");

        int yearLevel =
                input.getIntExtra("YEAR_LEVEL", 0);

        int duration =
                input.getIntExtra("DURATION", 0);

        int internshipId =
                input.getIntExtra("INTERNSHIP_ID", -1);

        ArrayList<String> skills =
                input.getStringArrayListExtra("SKILLS");

        ArrayList<String> interests =
                input.getStringArrayListExtra("INTERESTS");

        // ======================================
        // STEP 2: VALIDATE INFORMATION
        // ======================================

        if (name == null || name.trim().isEmpty()
                || yearLevel < 1 || yearLevel > 4
                || duration <= 0
                || internshipId <= 0
                || skills == null || skills.isEmpty()
                || interests == null || interests.isEmpty()) {

            Toast.makeText(
                    this,
                    "Missing student or internship information.",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        // ======================================
        // STEP 3: CREATE STUDENT OBJECT
        // ======================================

        Student student = new Student(
                name,
                skills,
                interests,
                yearLevel,
                duration
        );

        // ======================================
        // STEP 4: RETRIEVE SELECTED INTERNSHIP
        // ======================================

        Internship internship;

        try {

            internship =
                    InternshipRepository.getInternshipByID(
                            internshipId
                    );

        } catch (IllegalArgumentException e) {

            Toast.makeText(
                    this,
                    "Selected internship not found.",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        // ======================================
        // STEP 5: RUN MATCHING ENGINE
        // ======================================

        InternshipMatchingMode matchingMode =
                new InternshipMatchingMode(internship);

        MatchResult result =
                matchingMode.execute(student);

        // ======================================
        // STEP 6: DISPLAY ALL RESULTS
        // ======================================

        displayMatchResult(result);

        // ======================================
        // STEP 7: CHECK AVAILABILITY
        // ======================================

        displayAvailabilityWarning(student, internship);

        // ======================================
        // STEP 8: DISPLAY LEARNING ROADMAP
        // ======================================

        displayLearningRoadmap(result);
    }

    // ==========================================
    // DISPLAY COMPATIBILITY RESULTS
    // ==========================================

    private void displayMatchResult(MatchResult result) {

        Internship internship = result.getInternship();

        // Internship information
        ((TextView) findViewById(R.id.tvInternshipTitle))
                .setText(internship.getTitle());

        ((TextView) findViewById(R.id.tvInternshipCompany))
                .setText(internship.getCompany());

        ((TextView) findViewById(R.id.tvInternshipDescription))
                .setText(internship.getDescription());

        // Compatibility score
        ((TextView) findViewById(R.id.tvCompatibilityScore))
                .setText(
                        String.format(
                                Locale.US,
                                "Compatibility: %.1f%%",
                                result.getCompatibilityScore()
                        )
                );

        // Eligibility
        TextView tvEligibilityStatus =
                findViewById(R.id.tvEligibilityStatus);

        if (result.isEligible()) {

            tvEligibilityStatus.setText("Eligible");

            tvEligibilityStatus.setTextColor(
                    Color.parseColor("#66E0BD")
            );

        } else {

            tvEligibilityStatus.setText("Not Yet Eligible");

            tvEligibilityStatus.setTextColor(
                    Color.parseColor("#FDBA74")
            );
        }

        // Internship requirements
        ((TextView) findViewById(R.id.tvInternshipRequirements))
                .setText(
                        "Duration: " +
                                internship.getDuration() +
                                " months\nMinimum Year Level: " +
                                internship.getMinYearLevel()
                );

        ((TextView) findViewById(R.id.tvRequiredSkills))
                .setText(
                        "Required Skills:\n" +
                                listToLines(internship.getRequiredSkills())
                );

        ((TextView) findViewById(R.id.tvRelatedInterests))
                .setText(
                        "Related Interests:\n" +
                                listToLines(internship.getRelatedInterests())
                );

        // Matched skills
        ((TextView) findViewById(R.id.tvMatchedSkills))
                .setText(
                        listToLines(result.getMatchedSkills())
                );

        // Missing skills
        TextView tvMissingSkills =
                findViewById(R.id.tvMissingSkills);

        if (result.getMissingSkills().isEmpty()) {

            tvMissingSkills.setText(
                    "None - you have all required skills."
            );

        } else {

            tvMissingSkills.setText(
                    listToLines(result.getMissingSkills())
            );
        }

        // Eligibility issues
        TextView tvEligibilityIssues =
                findViewById(R.id.tvEligibilityIssues);

        if (result.getEligibilityIssues().isEmpty()) {

            tvEligibilityIssues.setText(
                    "None - you meet the year-level requirement."
            );

        } else {

            tvEligibilityIssues.setText(
                    listToLines(result.getEligibilityIssues())
            );
        }
    }

    // ==========================================
    // NEW: AVAILABILITY WARNING
    // ==========================================

    private void displayAvailabilityWarning(
            Student student,
            Internship internship) {

        tvDurationWarning =
                findViewById(R.id.tvDurationWarning);

        String warning =
                AvailabilityWarningService.getWarning(
                        student,
                        internship
                );

        if (warning != null && !warning.isEmpty()) {

            // Show a warning if availability is insufficient
            tvDurationWarning.setText(warning);
            tvDurationWarning.setVisibility(View.VISIBLE);

        } else {

            // Hide warning when availability is sufficient
            tvDurationWarning.setVisibility(View.GONE);
        }
    }

    // ==========================================
    // DISPLAY LEARNING ROADMAP
    // ==========================================

    private void displayLearningRoadmap(MatchResult result) {

        TextView tvCareerName =
                findViewById(R.id.tvCareerName);

        TextView tvCareerDescription =
                findViewById(R.id.tvCareerDescription);

        btnCareerRoadmap =
                findViewById(R.id.btnCareerRoadmap);

        tvNoSkillRoadmaps =
                findViewById(R.id.tvNoSkillRoadmaps);

        rvSkillRoadmaps =
                findViewById(R.id.rvSkillRoadmaps);

        rvSkillRoadmaps.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvSkillRoadmaps.setNestedScrollingEnabled(false);

        // Career roadmap
        Roadmap career =
                LearningMapService.recommendCareerRoadmap(
                        result
                );

        if (career == null) {

            tvCareerName.setText(
                    "No career roadmap available"
            );

            tvCareerDescription.setText(
                    "No career resource is mapped to this internship."
            );

            btnCareerRoadmap.setEnabled(false);
            btnCareerRoadmap.setOnClickListener(null);

        } else {

            tvCareerName.setText(career.getName());

            tvCareerDescription.setText(
                    career.getDescription()
            );

            btnCareerRoadmap.setEnabled(true);

            btnCareerRoadmap.setOnClickListener(v ->
                    openRoadmap(career.getUrl())
            );
        }

        // Roadmaps for missing skills
        ArrayList<Roadmap> skillRoadmaps =
                LearningMapService.recommendSkillRoadmaps(
                        result
                );

        if (skillRoadmaps.isEmpty()) {

            rvSkillRoadmaps.setAdapter(null);
            rvSkillRoadmaps.setVisibility(View.GONE);

            tvNoSkillRoadmaps.setVisibility(View.VISIBLE);

            if (result.getMissingSkills().isEmpty()) {

                tvNoSkillRoadmaps.setText(
                        "You have no missing required skills!"
                );

            } else {

                tvNoSkillRoadmaps.setText(
                        "No curated roadmaps are available " +
                                "for these missing skills."
                );
            }

        } else {

            tvNoSkillRoadmaps.setVisibility(View.GONE);

            rvSkillRoadmaps.setVisibility(View.VISIBLE);

            SkillRoadmapAdapter adapter =
                    new SkillRoadmapAdapter(
                            skillRoadmaps,
                            roadmap -> openRoadmap(roadmap.getUrl())
                    );

            rvSkillRoadmaps.setAdapter(adapter);
        }
    }

    // ==========================================
    // FORMAT LISTS AS BULLET POINTS
    // ==========================================

    private String listToLines(List<String> items) {

        if (items == null || items.isEmpty()) {
            return "None";
        }

        StringBuilder text = new StringBuilder();

        for (String item : items) {

            if (text.length() > 0) {
                text.append("\n");
            }

            text.append("• ").append(item);
        }

        return text.toString();
    }

    // ==========================================
    // OPEN ROADMAP LINK
    // ==========================================

    private void openRoadmap(String url) {

        if (TextUtils.isEmpty(url)
                || !url.startsWith("https://")) {

            Toast.makeText(
                    this,
                    "Invalid roadmap link.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Intent intent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
        );

        try {

            startActivity(intent);

        } catch (ActivityNotFoundException e) {

            Toast.makeText(
                    this,
                    "No browser found to open the roadmap.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
