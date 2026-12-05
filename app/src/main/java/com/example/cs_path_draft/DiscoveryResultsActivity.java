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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.cs_path_draft.models.Student;
import com.example.cs_path_draft.models.MatchResult;
import com.example.cs_path_draft.models.InternshipMatchResult;
import com.example.cs_path_draft.models.Roadmap;

import com.example.cs_path_draft.modes.MatchingMode;
import com.example.cs_path_draft.modes.DiscoveryMode;

import com.example.cs_path_draft.services.LearningMapService;
import com.example.cs_path_draft.services.AvailabilityWarningService;

import java.util.ArrayList;
import java.util.List;

public class DiscoveryResultsActivity extends AppCompatActivity {
    private ViewPager2 pager;

    private TextView pageCount;
    private TextView emptyState;

    private Button btnEligible;
    private Button btnIneligible;

    private View btnPreviousCard;
    private View btnNextCard;

    private TextView tvDurationWarning;
    private Student student;
    private View layoutRoadmapSection;

    private TextView tvRoadmapSubtitle;
    private TextView tvCareerName;
    private TextView tvCareerDescription;
    private TextView tvNoSkillRoadmaps;
    private TextView tvMissingCount;

    private Button btnCareerRoadmap;
    private View btnEditDetails;

    private RecyclerView rvSkillRoadmaps;

    private List<MatchResult> eligibleMatches;
    private List<MatchResult> ineligibleMatches;
    private List<MatchResult> currentMatches;

    private InternshipCardAdapter eligibleAdapter;
    private InternshipCardAdapter ineligibleAdapter;

    private boolean showingEligible = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_discovery_results
        );

        initializeViews();
        initializeNavigation();
        initializeCardAnimations();

        String name =
                getIntent().getStringExtra("STUDENT_NAME");

        int yearLevel =
                getIntent().getIntExtra("YEAR_LEVEL", 0);

        int availableMonths =
                getIntent().getIntExtra("DURATION", 0);

        ArrayList<String> skills =
                getIntent().getStringArrayListExtra("SKILLS");

        ArrayList<String> interests =
                getIntent().getStringArrayListExtra("INTERESTS");

        if (name == null || name.trim().isEmpty()
                || yearLevel < 1 || yearLevel > 4
                || availableMonths <= 0
                || skills == null || skills.isEmpty()
                || interests == null || interests.isEmpty()) {

            showError("Invalid matching details.");
            return;
        }

        String firstName = name.trim().split("\\s+")[0];
        ((TextView) findViewById(R.id.tvResultsTitle))
                .setText(firstName + ", your matches are ready.");

        student = new Student(
                name,
                skills,
                interests,
                yearLevel,
                availableMonths
        );

        MatchingMode<InternshipMatchResult> discoveryMode =
                new DiscoveryMode();

        InternshipMatchResult discoveryResult =
                discoveryMode.execute(student);

        eligibleMatches =
                discoveryResult.getEligibleInternships();

        ineligibleMatches =
                discoveryResult.getIneligibleInternships();

        eligibleAdapter =
                new InternshipCardAdapter(eligibleMatches);

        ineligibleAdapter =
                new InternshipCardAdapter(ineligibleMatches);

        rvSkillRoadmaps.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvSkillRoadmaps.setNestedScrollingEnabled(false);

        btnEligible.setOnClickListener(
                v -> showCategory(true)
        );

        btnIneligible.setOnClickListener(
                v -> showCategory(false)
        );

        pager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {

                    @Override
                    public void onPageSelected(int position) {
                        super.onPageSelected(position);

                        updatePageCounter(position);
                        updateRoadmap(position);
                    }
                }
        );

        showCategory(true);
    }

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

        btnPreviousCard =
                findViewById(R.id.btnPreviousCard);

        btnNextCard =
                findViewById(R.id.btnNextCard);

        tvDurationWarning =
                findViewById(R.id.tvDurationWarning);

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

        tvMissingCount =
                findViewById(R.id.tvMissingCount);

        btnCareerRoadmap =
                findViewById(R.id.btnCareerRoadmap);

        btnEditDetails =
                findViewById(R.id.btnEditDetails);

        rvSkillRoadmaps =
                findViewById(R.id.rvSkillRoadmaps);
    }

    private void initializeNavigation() {

        findViewById(R.id.btnBack)
                .setOnClickListener(v -> finish());

        btnEditDetails.setOnClickListener(v -> finish());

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
    }

    private void initializeCardAnimations() {

        pager.setPageTransformer((page, position) -> {

            float distance =
                    Math.min(1f, Math.abs(position));

            float scale =
                    1f - (0.08f * distance);

            float alpha =
                    1f - (0.28f * distance);

            page.setScaleY(scale);
            page.setAlpha(alpha);
        });

        btnPreviousCard.setOnClickListener(v -> {

            int current =
                    pager.getCurrentItem();

            if (current > 0) {

                pager.setCurrentItem(
                        current - 1,
                        true
                );
            }
        });

        btnNextCard.setOnClickListener(v -> {

            int current =
                    pager.getCurrentItem();

            if (currentMatches != null
                    && current + 1 < currentMatches.size()) {

                pager.setCurrentItem(
                        current + 1,
                        true
                );
            }
        });
    }

    private void showCategory(boolean eligible) {

        showingEligible = eligible;

        currentMatches = eligible
                ? eligibleMatches
                : ineligibleMatches;

        InternshipCardAdapter selectedAdapter = eligible
                ? eligibleAdapter
                : ineligibleAdapter;

        updateCategoryButtons();

        if (currentMatches == null
                || currentMatches.isEmpty()) {

            pager.setAdapter(null);
            pager.setVisibility(View.GONE);

            emptyState.setVisibility(View.VISIBLE);

            emptyState.setText(
                    eligible
                            ? "No recommended internships found."
                            : "No other opportunities found."
            );

            pageCount.setText("0 internships");

            layoutRoadmapSection.setVisibility(View.GONE);
            tvDurationWarning.setVisibility(View.GONE);

            updateArrowButtons(0);
            return;
        }

        emptyState.setVisibility(View.GONE);
        pager.setVisibility(View.VISIBLE);

        pager.setAdapter(selectedAdapter);
        pager.setCurrentItem(0, false);

        updatePageCounter(0);
        updateRoadmap(0);
    }

    private void updatePageCounter(int position) {

        if (currentMatches == null
                || currentMatches.isEmpty()) {

            pageCount.setText("0 internships");
            updateArrowButtons(0);
            return;
        }

        if (position < 0
                || position >= currentMatches.size()) {
            return;
        }

        pageCount.setText(
                (position + 1) +
                        " of " +
                        currentMatches.size() +
                        " internships"
        );

        updateArrowButtons(position);
    }

    private void updateArrowButtons(int position) {

        boolean hasMatches =
                currentMatches != null
                        && !currentMatches.isEmpty();

        boolean hasPrevious =
                hasMatches && position > 0;

        boolean hasNext =
                hasMatches
                        && position < currentMatches.size() - 1;

        btnPreviousCard.setEnabled(hasPrevious);
        btnNextCard.setEnabled(hasNext);

        btnPreviousCard.setAlpha(
                hasPrevious ? 1f : 0.35f
        );

        btnNextCard.setAlpha(
                hasNext ? 1f : 0.35f
        );
    }
    private void updateRoadmap(int position) {

        if (currentMatches == null
                || position < 0
                || position >= currentMatches.size()) {

            layoutRoadmapSection.setVisibility(View.GONE);
            tvDurationWarning.setVisibility(View.GONE);

            return;
        }

        MatchResult matchResult =
                currentMatches.get(position);

        String warning =
                AvailabilityWarningService.getWarning(
                        student,
                        matchResult.getInternship()
                );

        if (warning != null && !warning.isEmpty()) {

            tvDurationWarning.setText(warning);
            tvDurationWarning.setVisibility(View.VISIBLE);

        } else {

            tvDurationWarning.setVisibility(View.GONE);
        }

        layoutRoadmapSection.setVisibility(View.VISIBLE);

        tvRoadmapSubtitle.setText(
                "Resources tailored to this internship " +
                        "and the skills you can develop."
        );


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


        int missingCount =
                matchResult.getMissingSkills().size();

        tvMissingCount.setText(
                missingCount + " MISSING"
        );


        ArrayList<Roadmap> skillRoadmaps =
                LearningMapService.recommendSkillRoadmaps(
                        matchResult
                );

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

            String careerLabel = careerRoadmap == null
                    ? "Skill learning roadmap"
                    : careerRoadmap.getName();

            SkillRoadmapAdapter roadmapAdapter =
                    new SkillRoadmapAdapter(
                            skillRoadmaps,
                            roadmap -> openRoadmap(
                                    roadmap.getUrl()
                            ),
                            careerLabel
                    );

            rvSkillRoadmaps.setAdapter(roadmapAdapter);
        }
    }

    private void openRoadmap(String url) {

        if (url == null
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
                    "No browser available to open the link.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void updateCategoryButtons() {

        int activeColor =
                Color.parseColor("#75ECC2");

        int inactiveColor =
                Color.parseColor("#1B3038");

        int darkText =
                Color.parseColor("#0C171E");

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

    private void showError(String message) {

        pager.setVisibility(View.GONE);

        emptyState.setVisibility(View.VISIBLE);
        emptyState.setText(message);

        pageCount.setText("");

        tvDurationWarning.setVisibility(View.GONE);
        layoutRoadmapSection.setVisibility(View.GONE);

        btnEligible.setEnabled(false);
        btnIneligible.setEnabled(false);

        updateArrowButtons(0);
    }
}
