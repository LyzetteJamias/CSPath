package com.example.cs_path_draft;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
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

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

public class InternshipMatchingResultsActivity
        extends AppCompatActivity {

    private RecyclerView rvSkillRoadmaps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_internship_matching_results
        );

        // ======================================
        // NAVIGATION
        // ======================================

        findViewById(R.id.btnBack)
                .setOnClickListener(v -> finish());

        findViewById(R.id.btnExploreAnother)
                .setOnClickListener(v -> finish());

        findViewById(R.id.btnHome)
                .setOnClickListener(v -> {

                    Intent home = new Intent(
                            this,
                            MainActivity.class
                    );

                    home.addFlags(
                            Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                    );

                    startActivity(home);
                });

        // ======================================
        // RECEIVE MATCHING DETAILS
        // ======================================

        Intent input = getIntent();

        String name =
                input.getStringExtra("STUDENT_NAME");

        int yearLevel =
                input.getIntExtra("YEAR_LEVEL", 0);

        int availableMonths =
                input.getIntExtra("DURATION", 0);

        int internshipId =
                input.getIntExtra("INTERNSHIP_ID", -1);

        ArrayList<String> skills =
                input.getStringArrayListExtra("SKILLS");

        ArrayList<String> interests =
                input.getStringArrayListExtra("INTERESTS");

        // ======================================
        // VALIDATE INPUT
        // ======================================

        if (name == null || name.trim().isEmpty()
                || yearLevel < 1 || yearLevel > 4
                || availableMonths <= 0
                || internshipId <= 0
                || skills == null || skills.isEmpty()
                || interests == null || interests.isEmpty()) {

            Toast.makeText(
                    this,
                    "Invalid student or internship details.",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        // ======================================
        // CREATE STUDENT
        // ======================================

        Student student = new Student(
                name,
                skills,
                interests,
                yearLevel,
                availableMonths
        );

        // ======================================
        // FIND SELECTED INTERNSHIP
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
                    "Selected internship could not be found.",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        // ======================================
        // USE EXISTING MATCHING ENGINE
        // ======================================

        InternshipMatchingMode mode =
                new InternshipMatchingMode(internship);

        MatchResult result =
                mode.execute(student);

        // ======================================
        // DISPLAY V4 REPORT
        // ======================================

        displayMatchResult(result, student);

        displayAvailabilityWarning(
                student,
                internship
        );

        displayLearningRoadmap(result);
    }

    // ==========================================
    // DISPLAY COMPATIBILITY REPORT
    // ==========================================

    private void displayMatchResult(
            MatchResult result,
            Student student) {

        Internship internship =
                result.getInternship();

        // ======================================
        // INTERNSHIP INFORMATION
        // ======================================

        ((TextView) findViewById(R.id.tvInternshipTitle))
                .setText(internship.getTitle());

        ((TextView) findViewById(R.id.tvInternshipCompany))
                .setText(internship.getCompany());

        ((TextView) findViewById(R.id.tvInternshipDescription))
                .setText(internship.getDescription());

        // ======================================
        // ANIMATED CIRCULAR COMPATIBILITY SCORE
        // ======================================

        ScoreRingView ring =
                findViewById(R.id.ringCompatibility);

        ring.setScore(
                result.getCompatibilityScore()
        );

        // ======================================
        // YEAR-LEVEL ELIGIBILITY BADGE
        // ======================================

        TextView status =
                findViewById(R.id.tvEligibilityStatus);

        if (result.isEligible()) {

            status.setText("✓ You are eligible");

        } else {

            status.setText("! Not yet eligible");
        }

        styleEligibilityBadge(
                status,
                result.isEligible()
        );

        // ======================================
        // SCORING EXPLANATION
        // ======================================

        TextView explanationToggle =
                findViewById(R.id.btnScoreExplanation);

        TextView explanation =
                findViewById(R.id.tvScoreExplanation);

        explanationToggle.setOnClickListener(v -> {

            boolean expanding =
                    explanation.getVisibility() != View.VISIBLE;

            explanation.setVisibility(
                    expanding ? View.VISIBLE : View.GONE
            );

            explanationToggle.setText(
                    expanding
                            ? "Hide scoring details  −"
                            : "How is this score calculated?  +"
            );
        });

        // ======================================
        // SUMMARY TILES
        // ======================================

        int matched =
                result.getMatchedSkills().size();

        int required =
                internship.getRequiredSkills().size();

        int missing =
                result.getMissingSkills().size();

        ((TextView) findViewById(R.id.tvMatchedCount))
                .setText(matched + " / " + required);

        ((TextView) findViewById(R.id.tvMissingCount))
                .setText(String.valueOf(missing));

        // ======================================
        // ROLE REQUIREMENTS
        // ======================================

        ((TextView) findViewById(R.id.tvInternshipRequirements))
                .setText(
                        "Minimum year level: Year " +
                                internship.getMinYearLevel() +
                                "\nRequired duration: " +
                                internship.getDuration() +
                                " months"
                );

        // ======================================
        // RELATED INTERESTS
        // ======================================

        int matchedInterests = 0;

        for (String requiredInterest :
                internship.getRelatedInterests()) {

            for (String studentInterest :
                    student.getInterests()) {

                if (requiredInterest.equalsIgnoreCase(
                        studentInterest)) {

                    matchedInterests++;
                    break;
                }
            }
        }

        ((TextView) findViewById(R.id.tvRelatedInterests))
                .setText(
                        "Related interests: " +
                                matchedInterests +
                                " / " +
                                internship.getRelatedInterests().size() +
                                " matched"
                );

        ((TextView) findViewById(R.id.tvRequiredSkills))
                .setText(
                        "Required skills: " +
                                formatList(
                                        internship.getRequiredSkills()
                                )
                );

        // ======================================
        // MATCHED SKILLS AS GREEN CHIPS
        // ======================================

        ChipGroup matchedGroup =
                findViewById(R.id.chipGroupMatchedSkills);

        TextView matchedEmpty =
                findViewById(R.id.tvMatchedSkills);

        displaySkillChips(
                matchedGroup,
                matchedEmpty,
                result.getMatchedSkills(),
                true
        );

        // ======================================
        // MISSING SKILLS AS AMBER CHIPS
        // ======================================

        ChipGroup missingGroup =
                findViewById(R.id.chipGroupMissingSkills);

        TextView missingEmpty =
                findViewById(R.id.tvMissingSkills);

        displaySkillChips(
                missingGroup,
                missingEmpty,
                result.getMissingSkills(),
                false
        );

        // ======================================
        // ELIGIBILITY EXPLANATION
        // ======================================

        TextView issues =
                findViewById(R.id.tvEligibilityIssues);

        if (result.getEligibilityIssues().isEmpty()) {

            issues.setText(
                    "You meet the minimum year-level " +
                            "requirement for this internship."
            );

        } else {

            issues.setText(
                    formatList(
                            result.getEligibilityIssues()
                    )
            );
        }
    }

    // ==========================================
    // STYLE ELIGIBILITY BADGE
    // ==========================================

    private void styleEligibilityBadge(
            TextView status,
            boolean eligible) {

        GradientDrawable badge =
                new GradientDrawable();

        badge.setShape(
                GradientDrawable.RECTANGLE
        );

        badge.setCornerRadius(dp(30));

        badge.setColor(
                Color.parseColor(
                        eligible ? "#173D33" : "#493626"
                )
        );

        status.setBackground(badge);

        status.setTextColor(
                Color.parseColor(
                        eligible ? "#75ECC2" : "#FFBE83"
                )
        );
    }

    // ==========================================
    // GENERATE SKILL CHIPS
    // ==========================================

    private void displaySkillChips(
            ChipGroup group,
            TextView emptyText,
            List<String> skills,
            boolean matched) {

        group.removeAllViews();

        if (skills == null || skills.isEmpty()) {

            group.setVisibility(View.GONE);

            emptyText.setText("None");
            emptyText.setVisibility(View.VISIBLE);

            return;
        }

        group.setVisibility(View.VISIBLE);
        emptyText.setVisibility(View.GONE);

        for (String skill : skills) {

            Chip chip = new Chip(this);

            chip.setText(
                    (matched ? "✓ " : "+ ") + skill
            );

            chip.setCheckable(false);
            chip.setClickable(false);
            chip.setCloseIconVisible(false);
            chip.setCheckedIconVisible(false);

            chip.setTextSize(12);

            chip.setTextColor(
                    Color.parseColor(
                            matched ? "#B5EAD5" : "#FFD3A8"
                    )
            );

            chip.setChipBackgroundColor(
                    ColorStateList.valueOf(
                            Color.parseColor(
                                    matched ? "#25453E" : "#403329"
                            )
                    )
            );

            chip.setChipStrokeColor(
                    ColorStateList.valueOf(
                            Color.parseColor(
                                    matched ? "#477766" : "#866344"
                            )
                    )
            );

            chip.setChipStrokeWidth(dp(1));
            chip.setChipCornerRadius(dp(40));
            chip.setChipMinHeight(dp(34));

            group.addView(chip);
        }
    }

    // ==========================================
    // DISPLAY NON-BLOCKING AVAILABILITY WARNING
    // ==========================================

    private void displayAvailabilityWarning(
            Student student,
            Internship internship) {

        TextView warningText =
                findViewById(R.id.tvDurationWarning);

        String warning =
                AvailabilityWarningService.getWarning(
                        student,
                        internship
                );

        if (warning != null && !warning.isEmpty()) {

            warningText.setText(warning);
            warningText.setVisibility(View.VISIBLE);

        } else {

            warningText.setVisibility(View.GONE);
        }
    }

    // ==========================================
    // DISPLAY LEARNING PATH
    // ==========================================

    private void displayLearningRoadmap(
            MatchResult result) {

        TextView careerName =
                findViewById(R.id.tvCareerName);

        TextView careerDescription =
                findViewById(R.id.tvCareerDescription);

        View careerButton =
                findViewById(R.id.btnCareerRoadmap);

        TextView missingCounter =
                findViewById(R.id.tvRoadmapMissingCount);

        TextView noSkills =
                findViewById(R.id.tvNoSkillRoadmaps);

        rvSkillRoadmaps =
                findViewById(R.id.rvSkillRoadmaps);

        rvSkillRoadmaps.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvSkillRoadmaps.setNestedScrollingEnabled(false);

        // ======================================
        // CAREER ROADMAP
        // ======================================

        Roadmap career =
                LearningMapService.recommendCareerRoadmap(
                        result
                );

        if (career != null) {

            careerName.setText(
                    career.getName()
            );

            careerDescription.setText(
                    career.getDescription()
            );

            careerButton.setEnabled(true);

            careerButton.setOnClickListener(v ->
                    openRoadmap(career.getUrl())
            );

        } else {

            careerName.setText(
                    "No career roadmap available"
            );

            careerDescription.setText(
                    "No career resource is mapped " +
                            "to this internship."
            );

            careerButton.setEnabled(false);
            careerButton.setOnClickListener(null);
        }

        // ======================================
        // SKILL ROADMAPS
        // ======================================

        int missing =
                result.getMissingSkills().size();

        missingCounter.setText(
                missing + " MISSING"
        );

        ArrayList<Roadmap> skillRoadmaps =
                LearningMapService.recommendSkillRoadmaps(
                        result
                );

        if (skillRoadmaps.isEmpty()) {

            rvSkillRoadmaps.setAdapter(null);
            rvSkillRoadmaps.setVisibility(View.GONE);

            noSkills.setVisibility(View.VISIBLE);

            noSkills.setText(
                    missing == 0
                            ? "You already have all the " +
                            "required skills for this internship!"
                            : "No learning resources are " +
                            "available for these missing skills."
            );

        } else {

            noSkills.setVisibility(View.GONE);
            rvSkillRoadmaps.setVisibility(View.VISIBLE);

            String careerLabel =
                    career == null
                            ? "Skill learning roadmap"
                            : career.getName();

            SkillRoadmapAdapter adapter =
                    new SkillRoadmapAdapter(
                            skillRoadmaps,
                            roadmap -> openRoadmap(
                                    roadmap.getUrl()
                            ),
                            careerLabel
                    );

            rvSkillRoadmaps.setAdapter(adapter);
        }
    }

    // ==========================================
    // OPEN ROADMAP LINK
    // ==========================================

    private void openRoadmap(String url) {

        if (url == null || !url.startsWith("https://")) {

            Toast.makeText(
                    this,
                    "Invalid learning resource link.",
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
                    "No browser available to open this link.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // ==========================================
    // FORMAT LISTS
    // ==========================================

    private String formatList(List<String> items) {

        if (items == null || items.isEmpty()) {
            return "None";
        }

        return TextUtils.join(", ", items);
    }

    // ==========================================
    // CONVERT DP TO PIXELS
    // ==========================================

    private int dp(float value) {

        return (int) (
                value *
                        getResources()
                                .getDisplayMetrics().density
                        + 0.5f
        );
    }
}
