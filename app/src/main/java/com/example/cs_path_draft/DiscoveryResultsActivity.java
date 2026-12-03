package com.example.cs_path_draft;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.cs_path_draft.models.Student;
import com.example.cs_path_draft.models.MatchResult;
import com.example.cs_path_draft.models.InternshipMatchResult;
import com.example.cs_path_draft.models.Roadmap;

import com.example.cs_path_draft.modes.DiscoveryMode;

import com.example.cs_path_draft.services.LearningMapService;
import com.example.cs_path_draft.services.AvailabilityWarningService;

import java.util.ArrayList;
import java.util.List;

public class DiscoveryResultsActivity extends AppCompatActivity {

    // ==========================================
    // INTERNSHIP DISCOVERY UI
    // ==========================================

    private ViewPager2 pager;
    private TextView pageCount;
    private TextView emptyState;

    private Button btnEligible;
    private Button btnIneligible;

    // ==========================================
    // LEARNING ROADMAP UI
    // ==========================================

    private ConstraintLayout layoutRoadmapSection;

    private TextView tvRoadmapSubtitle;
    private TextView tvCareerName;
    private TextView tvCareerDescription;
    private TextView tvNoSkillRoadmaps;

    private Button btnCareerRoadmap;
    private RecyclerView rvSkillRoadmaps;

    // ==========================================
    // AVAILABILITY WARNING
    // ==========================================

    private TextView tvDurationWarning;

    // Store the student's profile for checking
    // availability against each internship.
    private Student student;

    // ==========================================
    // MATCHING RESULTS
    // ==========================================

    private List<MatchResult> eligibleMatches;
    private List<MatchResult> ineligibleMatches;
    private List<MatchResult> currentMatches;

    private InternshipCardAdapter eligibleAdapter;
    private InternshipCardAdapter ineligibleAdapter;

    private boolean showingEligible = true;

    // ==========================================
    // ON CREATE
    // ==========================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_discovery_results);

        // STEP 1: Initialize UI components
        initializeViews();

        // ==========================================
        // BACK BUTTON
        // ==========================================

        Button backButton = findViewById(R.id.btnBack);

        backButton.setOnClickListener(v -> finish());

        // ==========================================
        // HOME BUTTON
        // ==========================================

        Button homeButton = findViewById(R.id.btnHome);

        homeButton.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DiscoveryResultsActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
        });

        // ==========================================
        // STEP 2: RECEIVE STUDENT INFORMATION
        // ==========================================

        String name =
                getIntent().getStringExtra("STUDENT_NAME");

        int yearLevel =
                getIntent().getIntExtra("YEAR_LEVEL", 0);

        int duration =
                getIntent().getIntExtra("DURATION", 0);

        ArrayList<String> skills =
                getIntent().getStringArrayListExtra("SKILLS");

        ArrayList<String> interests =
                getIntent().getStringArrayListExtra("INTERESTS");

        // ==========================================
        // STEP 3: VALIDATE STUDENT PROFILE
        // ==========================================

        if (name == null || name.trim().isEmpty()
                || yearLevel < 1 || yearLevel > 4
                || duration <= 0
                || skills == null || skills.isEmpty()
                || interests == null || interests.isEmpty()) {

            showError("Invalid student profile.");
            return;
        }

        // ==========================================
        // STEP 4: CREATE STUDENT OBJECT
        // ==========================================

        // Save Student as a class-level variable
        // so updateRoadmap() can access availability.

        student = new Student(
                name,
                skills,
                interests,
                yearLevel,
                duration
        );

        // ==========================================
        // STEP 5: RUN DISCOVERY MODE
        // ==========================================

        DiscoveryMode discoveryMode =
                new DiscoveryMode();

        InternshipMatchResult discoveryResult =
                discoveryMode.execute(student);

        // ==========================================
        // STEP 6: STORE MATCHING RESULTS
        // ==========================================

        eligibleMatches =
                discoveryResult.getEligibleInternships();

        ineligibleMatches =
                discoveryResult.getIneligibleInternships();

        // ==========================================
        // STEP 7: CREATE INTERNSHIP ADAPTERS
        // ==========================================

        eligibleAdapter =
                new InternshipCardAdapter(eligibleMatches);

        ineligibleAdapter =
                new InternshipCardAdapter(ineligibleMatches);

        // ==========================================
        // STEP 8: INITIALIZE ROADMAP LIST
        // ==========================================

        rvSkillRoadmaps.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // Let the outer NestedScrollView handle
        // scrolling instead of the RecyclerView.
        rvSkillRoadmaps.setNestedScrollingEnabled(false);

        // ==========================================
        // STEP 9: CATEGORY BUTTON LISTENERS
        // ==========================================

        btnEligible.setOnClickListener(v ->
                showCategory(true)
        );

        btnIneligible.setOnClickListener(v ->
                showCategory(false)
        );

        // ==========================================
        // STEP 10: DETECT INTERNSHIP CARD SWIPES
        // ==========================================

        pager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {

                    @Override
                    public void onPageSelected(int position) {
                        super.onPageSelected(position);

                        // Update match number
                        updatePageCounter(position);

                        // Update availability warning
                        // and learning roadmap together.
                        updateRoadmap(position);
                    }
                }
        );

        // ==========================================
        // STEP 11: DISPLAY RECOMMENDATIONS
        // ==========================================

        showCategory(true);
    }

    // ==========================================
    // INITIALIZE VIEWS
    // ==========================================

    private void initializeViews() {

        pager =
                findViewById(R.id.pagerInternships);

        pageCount =
                findViewById(R.id.tvPageCount);

        emptyState =
                findViewById(R.id.tvEmptyState);

        btnEligible =
                findViewById(R.id.btnEligible);

        btnIneligible =
                findViewById(R.id.btnIneligible);

        // Availability warning
        tvDurationWarning =
                findViewById(R.id.tvDurationWarning);

        // Learning Roadmap components
        layoutRoadmapSection =
                findViewById(R.id.layoutRoadmapSection);

        tvRoadmapSubtitle =
                findViewById(R.id.tvRoadmapSubtitle);

        tvCareerName =
                findViewById(R.id.tvCareerName);

        tvCareerDescription =
                findViewById(R.id.tvCareerDescription);

        tvNoSkillRoadmaps =
                findViewById(R.id.tvNoSkillRoadmaps);

        btnCareerRoadmap =
                findViewById(R.id.btnCareerRoadmap);

        rvSkillRoadmaps =
                findViewById(R.id.rvSkillRoadmaps);
    }

    // ==========================================
    // SWITCH INTERNSHIP CATEGORIES
    // ==========================================

    private void showCategory(boolean eligible) {

        showingEligible = eligible;

        currentMatches = eligible
                ? eligibleMatches
                : ineligibleMatches;

        InternshipCardAdapter selectedAdapter = eligible
                ? eligibleAdapter
                : ineligibleAdapter;

        updateCategoryButtons();

        // ==========================================
        // IF NO INTERNSHIPS ARE AVAILABLE
        // ==========================================

        if (currentMatches == null
                || currentMatches.isEmpty()) {

            pager.setAdapter(null);
            pager.setVisibility(View.INVISIBLE);

            emptyState.setVisibility(View.VISIBLE);

            emptyState.setText(
                    eligible
                            ? "No eligible internships found."
                            : "No other opportunities found."
            );

            pageCount.setText("0 matches");

            // Hide the availability warning
            tvDurationWarning.setVisibility(View.GONE);

            // Hide the Learning Roadmap
            layoutRoadmapSection.setVisibility(View.GONE);

            return;
        }

        // ==========================================
        // DISPLAY INTERNSHIP CARDS
        // ==========================================

        emptyState.setVisibility(View.GONE);
        pager.setVisibility(View.VISIBLE);

        pager.setAdapter(selectedAdapter);
        pager.setCurrentItem(0, false);

        // Show first internship with warning
        // and corresponding Learning Roadmap.
        updatePageCounter(0);
        updateRoadmap(0);
    }

    // ==========================================
    // UPDATE PAGE COUNTER
    // ==========================================

    private void updatePageCounter(int position) {

        if (currentMatches == null
                || currentMatches.isEmpty()) {

            pageCount.setText("0 matches");
            return;
        }

        if (position >= 0
                && position < currentMatches.size()) {

            pageCount.setText(
                    "Match " + (position + 1) +
                            " of " + currentMatches.size()
            );
        }
    }

    // ==========================================
    // UPDATE AVAILABILITY WARNING
    // ==========================================

    private void updateAvailabilityWarning(
            MatchResult matchResult) {

        // Obtain the message from our backend service.
        String warning =
                AvailabilityWarningService.getWarning(
                        student,
                        matchResult.getInternship()
                );

        // Display warning if student's availability
        // is shorter than the internship duration.
        if (warning != null && !warning.isEmpty()) {

            tvDurationWarning.setText(warning);
            tvDurationWarning.setVisibility(View.VISIBLE);

        } else {

            // No warning when availability is enough.
            tvDurationWarning.setVisibility(View.GONE);
        }
    }

    // ==========================================
    // UPDATE ROADMAP FOR CURRENT INTERNSHIP
    // ==========================================

    private void updateRoadmap(int position) {

        // ==========================================
        // CHECK WHETHER POSITION IS VALID
        // ==========================================

        if (currentMatches == null
                || position < 0
                || position >= currentMatches.size()) {

            layoutRoadmapSection.setVisibility(View.GONE);

            tvDurationWarning.setVisibility(View.GONE);

            return;
        }

        MatchResult matchResult =
                currentMatches.get(position);

        // ==========================================
        // STEP 1: UPDATE AVAILABILITY WARNING
        // ==========================================

        updateAvailabilityWarning(matchResult);

        // ==========================================
        // STEP 2: SHOW LEARNING ROADMAP
        // ==========================================

        layoutRoadmapSection.setVisibility(View.VISIBLE);

        // Display the internship that the roadmap
        // currently belongs to.
        tvRoadmapSubtitle.setText(
                "Learning resources for " +
                        matchResult.getInternship().getTitle()
        );

        // ==========================================
        // STEP 3: GET CAREER ROADMAP
        // ==========================================

        Roadmap careerRoadmap =
                LearningMapService.recommendCareerRoadmap(
                        matchResult
                );

        if (careerRoadmap != null) {

            tvCareerName.setText(
                    careerRoadmap.getName()
            );

            tvCareerDescription.setText(
                    careerRoadmap.getDescription()
            );

            btnCareerRoadmap.setEnabled(true);

            btnCareerRoadmap.setOnClickListener(v ->
                    openRoadmap(careerRoadmap.getUrl())
            );

        } else {

            tvCareerName.setText(
                    "No Career Roadmap"
            );

            tvCareerDescription.setText(
                    "No career roadmap is available."
            );

            btnCareerRoadmap.setEnabled(false);

            btnCareerRoadmap.setOnClickListener(null);
        }

        // ==========================================
        // STEP 4: GET MISSING SKILL ROADMAPS
        // ==========================================

        ArrayList<Roadmap> skillRoadmaps =
                LearningMapService.recommendSkillRoadmaps(
                        matchResult
                );

        // ==========================================
        // STEP 5: DISPLAY SKILL ROADMAPS
        // ==========================================

        if (skillRoadmaps.isEmpty()) {

            rvSkillRoadmaps.setAdapter(null);
            rvSkillRoadmaps.setVisibility(View.GONE);

            tvNoSkillRoadmaps.setVisibility(View.VISIBLE);

            if (matchResult.getMissingSkills().isEmpty()) {

                tvNoSkillRoadmaps.setText(
                        "You already have all the required " +
                                "skills for this internship!"
                );

            } else {

                tvNoSkillRoadmaps.setText(
                        "No learning resources are available " +
                                "for the missing skills."
                );
            }

        } else {

            tvNoSkillRoadmaps.setVisibility(View.GONE);
            rvSkillRoadmaps.setVisibility(View.VISIBLE);

            SkillRoadmapAdapter roadmapAdapter =
                    new SkillRoadmapAdapter(
                            skillRoadmaps,
                            roadmap -> openRoadmap(
                                    roadmap.getUrl()
                            )
                    );

            rvSkillRoadmaps.setAdapter(roadmapAdapter);
        }
    }

    // ==========================================
    // OPEN ROADMAP IN BROWSER
    // ==========================================

    private void openRoadmap(String url) {

        if (url == null || !url.startsWith("https://")) {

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
                    "No browser is available to open the link.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // ==========================================
    // UPDATE CATEGORY BUTTON COLORS
    // ==========================================

    private void updateCategoryButtons() {

        int activeColor =
                Color.parseColor("#66E0BD");

        int inactiveColor =
                Color.parseColor("#314461");

        int darkText =
                Color.parseColor("#0D1526");

        btnEligible.setBackgroundTintList(
                ColorStateList.valueOf(
                        showingEligible
                                ? activeColor
                                : inactiveColor
                )
        );

        btnIneligible.setBackgroundTintList(
                ColorStateList.valueOf(
                        showingEligible
                                ? inactiveColor
                                : activeColor
                )
        );

        btnEligible.setTextColor(
                showingEligible
                        ? darkText
                        : Color.WHITE
        );

        btnIneligible.setTextColor(
                showingEligible
                        ? Color.WHITE
                        : darkText
        );
    }

    // ==========================================
    // DISPLAY ERROR
    // ==========================================

    private void showError(String message) {

        pager.setVisibility(View.INVISIBLE);

        emptyState.setVisibility(View.VISIBLE);
        emptyState.setText(message);

        pageCount.setText("");

        // Hide roadmap and warning when invalid
        layoutRoadmapSection.setVisibility(View.GONE);
        tvDurationWarning.setVisibility(View.GONE);

        btnEligible.setEnabled(false);
        btnIneligible.setEnabled(false);
    }
}
