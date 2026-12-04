package com.example.cs_path_draft;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cs_path_draft.cv.CvParser;
import com.example.cs_path_draft.cv.CvTextExtractor;
import com.example.cs_path_draft.models.Internship;
import com.example.cs_path_draft.repositories.InternshipRepository;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

public class StudentProfileActivity extends AppCompatActivity {

    // AVAILABLE SKILLS AND INTERESTS

    private final ArrayList<String> availableSkills =
            new ArrayList<>();

    private final ArrayList<String> availableInterests =
            new ArrayList<>();

    // SELECTED SKILLS AND INTERESTS

    private final LinkedHashSet<String> selectedSkills =
            new LinkedHashSet<>();

    private final LinkedHashSet<String> selectedInterests =
            new LinkedHashSet<>();

    // UI COMPONENTS

    private Spinner yearSpinner;
    private Spinner monthsSpinner;

    private ChipGroup skillsGroup;
    private ChipGroup interestsGroup;

    private EditText skillsSearch;
    private EditText interestsSearch;

    private TextView skillsCount;
    private TextView interestsCount;
    private TextView profileDescription;

    private Button skillsToggle;
    private Button interestsToggle;
    private Button importCvButton;

    private boolean showAllSkills = false;
    private boolean showAllInterests = false;

    private String selectedMode;

    // ==========================================
    // DIRECT PDF PICKER
    // ==========================================

    private final ActivityResultLauncher<String[]> pdfPicker =
            registerForActivityResult(
                    new ActivityResultContracts.OpenDocument(),
                    uri -> {

                        if (uri != null) {
                            processPdf(uri);
                        }
                    }
            );

    // ==========================================
    // ON CREATE
    // ==========================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_student_profile);

        // BACK BUTTON

        findViewById(R.id.btnBack)
                .setOnClickListener(v -> finish());

        // HOME BUTTON

        findViewById(R.id.btnHome)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            this,
                            MainActivity.class
                    );

                    intent.addFlags(
                            Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                    );

                    startActivity(intent);
                });

        // RECEIVE SELECTED MODE

        selectedMode =
                getIntent().getStringExtra("SELECTED_MODE");

        if (!"DISCOVERY".equals(selectedMode)
                && !"MATCHING".equals(selectedMode)) {

            Toast.makeText(
                    this,
                    "Choose a matching mode first.",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }

        // INITIALIZE VIEWS

        yearSpinner =
                findViewById(R.id.spYearLevel);

        monthsSpinner =
                findViewById(R.id.spAvailableMonths);

        skillsGroup =
                findViewById(R.id.chipGroupSkills);

        interestsGroup =
                findViewById(R.id.chipGroupInterests);

        skillsSearch =
                findViewById(R.id.etSkillsSearch);

        interestsSearch =
                findViewById(R.id.etInterestsSearch);

        skillsCount =
                findViewById(R.id.tvSkillsCount);

        interestsCount =
                findViewById(R.id.tvInterestsCount);

        skillsToggle =
                findViewById(R.id.btnSelectSkills);

        interestsToggle =
                findViewById(R.id.btnSelectInterests);

        profileDescription =
                findViewById(R.id.tvProfileDescription);

        importCvButton =
                findViewById(R.id.btnImportCV);

        // YEAR LEVEL OPTIONS

        String[] years = {
                "Year 1",
                "Year 2",
                "Year 3",
                "Year 4"
        };

        yearSpinner.setAdapter(
                createSpinnerAdapter(years)
        );

        yearSpinner.setSelection(1);

        // AVAILABLE MONTHS

        String[] months = new String[24];

        for (int i = 0; i < months.length; i++) {

            int month = i + 1;

            months[i] = month +
                    (month == 1 ? " month" : " months");
        }

        monthsSpinner.setAdapter(
                createSpinnerAdapter(months)
        );

        monthsSpinner.setSelection(2);

        // LOAD REPOSITORY DATA

        loadAvailableOptions();

        // SUPPORT OLD CV INTENT DATA IF PRESENT

        loadCVInformationFromIntent();

        // SEARCH LISTENERS

        skillsSearch.addTextChangedListener(
                createTextWatcher(this::renderSkills)
        );

        interestsSearch.addTextChangedListener(
                createTextWatcher(this::renderInterests)
        );

        // VIEW ALL SKILLS

        skillsToggle.setOnClickListener(v -> {

            showAllSkills = !showAllSkills;
            renderSkills();
        });

        // VIEW ALL INTERESTS

        interestsToggle.setOnClickListener(v -> {

            showAllInterests = !showAllInterests;
            renderInterests();
        });

        // CONTINUE BUTTON

        Button continueButton =
                findViewById(R.id.btnSubmitProfile);

        if ("DISCOVERY".equals(selectedMode)) {

            continueButton.setText(
                    "Discover internships"
            );

        } else {

            continueButton.setText(
                    "Choose an internship"
            );
        }

        continueButton.setOnClickListener(
                v -> submitDetails()
        );

        // ==========================================
        // IMPORTANT CHANGE:
        // IMPORT PDF DIRECTLY FROM THIS SCREEN
        // ==========================================

        importCvButton.setOnClickListener(v -> {

            pdfPicker.launch(
                    new String[]{"application/pdf"}
            );
        });

        // DISPLAY INITIAL OPTIONS

        renderSkills();
        renderInterests();
    }

    // ==========================================
    // PROCESS SELECTED PDF
    // ==========================================

    private void processPdf(Uri pdfUri) {

        importCvButton.setEnabled(false);

        profileDescription.setText(
                "Reading your PDF CV..."
        );

        // PDF extraction runs off the UI thread.

        new Thread(() -> {

            try {

                // EXTRACT PDF TEXT

                CvTextExtractor extractor =
                        new CvTextExtractor();

                String extractedText =
                        extractor.extractPdfText(
                                getApplicationContext(),
                                pdfUri
                        );

                // VALIDATE PDF TEXT

                if (extractedText == null ||
                        extractedText.trim().isEmpty()) {

                    showPdfError(
                            "No readable text was found. " +
                                    "Please use a text-based PDF " +
                                    "or select your skills manually."
                    );

                    return;
                }

                // PARSE THE PDF

                CvParser parser =
                        new CvParser();

                int extractedYear =
                        parser.extractYearLevel(
                                extractedText
                        );

                ArrayList<String> extractedSkills =
                        parser.extractSkills(
                                extractedText
                        );

                // UPDATE THE EXISTING FORM

                runOnUiThread(() -> {

                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    importCvButton.setEnabled(true);

                    // Apply detected year level.

                    if (extractedYear >= 1 &&
                            extractedYear <= 4) {

                        yearSpinner.setSelection(
                                extractedYear - 1
                        );
                    }

                    // Add recognized technical skills.

                    int addedSkills =
                            addExtractedSkills(
                                    extractedSkills
                            );

                    // Refresh the visible skill chips.

                    renderSkills();

                    String message =
                            "PDF imported. " +
                                    addedSkills +
                                    " new skill(s) selected. " +
                                    "Review your details below.";

                    // Handle missing year level.

                    if (extractedYear == 0) {

                        message +=
                                " Year level was not detected. " +
                                        "Please verify your year level manually.";
                    }

                    // Handle missing technical skills.

                    if (extractedSkills == null ||
                            extractedSkills.isEmpty()) {

                        message +=
                                " No matching skills were detected. " +
                                        "You can select skills manually.";
                    }

                    profileDescription.setText(message);

                    Toast.makeText(
                            this,
                            "PDF import completed",
                            Toast.LENGTH_SHORT
                    ).show();
                });

            } catch (IOException | SecurityException e) {

                showPdfError(
                        "Unable to read this PDF. " +
                                "It may be damaged, protected, " +
                                "or inaccessible. Try another PDF."
                );

            } catch (RuntimeException e) {

                showPdfError(
                        "PDF processing failed. " +
                                "Please try another PDF or " +
                                "enter your details manually."
                );
            }

        }).start();
    }

    // ==========================================
    // DISPLAY PDF ERROR
    // ==========================================

    private void showPdfError(String message) {

        runOnUiThread(() -> {

            if (isFinishing() || isDestroyed()) {
                return;
            }

            importCvButton.setEnabled(true);
            profileDescription.setText(message);

            Toast.makeText(
                    this,
                    message,
                    Toast.LENGTH_LONG
            ).show();
        });
    }

    // ==========================================
    // ADD EXTRACTED SKILLS
    // ==========================================

    private int addExtractedSkills(
            List<String> extractedSkills) {

        int added = 0;

        if (extractedSkills == null) {
            return 0;
        }

        for (String extracted : extractedSkills) {

            for (String available : availableSkills) {

                if (available.equalsIgnoreCase(extracted)) {

                    if (selectedSkills.add(available)) {
                        added++;
                    }

                    break;
                }
            }
        }

        return added;
    }

    // ==========================================
    // SUPPORT EXISTING CV INTENT DATA
    // ==========================================

    private void loadCVInformationFromIntent() {

        String source =
                getIntent().getStringExtra("PROFILE_SOURCE");

        if (!"CV".equals(source)) {
            return;
        }

        int year =
                getIntent().getIntExtra("YEAR_LEVEL", 0);

        if (year >= 1 && year <= 4) {

            yearSpinner.setSelection(year - 1);
        }

        ArrayList<String> extractedSkills =
                getIntent().getStringArrayListExtra("SKILLS");

        addExtractedSkills(extractedSkills);

        profileDescription.setText(
                "Review your imported CV details, " +
                        "then select your career interests " +
                        "before continuing."
        );
    }

    // ==========================================
    // SPINNER ADAPTER
    // ==========================================

    private ArrayAdapter<String> createSpinnerAdapter(
            String[] options) {

        ArrayAdapter<String> adapter =
                new ArrayAdapter<String>(
                        this,
                        android.R.layout.simple_spinner_item,
                        options
                ) {

                    @Override
                    public View getView(
                            int position,
                            View convertView,
                            ViewGroup parent) {

                        TextView view = (TextView)
                                super.getView(
                                        position,
                                        convertView,
                                        parent
                                );

                        view.setTextColor(
                                Color.parseColor("#F0F7F7")
                        );

                        view.setTextSize(13);

                        return view;
                    }

                    @Override
                    public View getDropDownView(
                            int position,
                            View convertView,
                            ViewGroup parent) {

                        TextView view = (TextView)
                                super.getDropDownView(
                                        position,
                                        convertView,
                                        parent
                                );

                        view.setTextColor(
                                Color.parseColor("#102029")
                        );

                        view.setTextSize(15);

                        return view;
                    }
                };

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        return adapter;
    }

    // ==========================================
    // LOAD SKILLS AND INTERESTS
    // ==========================================

    private void loadAvailableOptions() {

        LinkedHashSet<String> skillSet =
                new LinkedHashSet<>();

        LinkedHashSet<String> interestSet =
                new LinkedHashSet<>();

        for (Internship internship :
                InternshipRepository.getAllInternships()) {

            skillSet.addAll(
                    internship.getRequiredSkills()
            );

            interestSet.addAll(
                    internship.getRelatedInterests()
            );
        }

        availableSkills.clear();
        availableInterests.clear();

        availableSkills.addAll(skillSet);
        availableInterests.addAll(interestSet);

        Collections.sort(
                availableSkills,
                String.CASE_INSENSITIVE_ORDER
        );

        Collections.sort(
                availableInterests,
                String.CASE_INSENSITIVE_ORDER
        );
    }

    // ==========================================
    // CREATE SEARCH LISTENER
    // ==========================================

    private TextWatcher createTextWatcher(
            Runnable action) {

        return new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s,
                    int start,
                    int count,
                    int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s,
                    int start,
                    int before,
                    int count) {

                action.run();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
    }

    // ==========================================
    // DISPLAY SKILLS
    // ==========================================

    private void renderSkills() {

        renderOptions(
                availableSkills,
                selectedSkills,
                skillsGroup,
                skillsSearch,
                skillsCount,
                skillsToggle,
                showAllSkills
        );
    }

    // ==========================================
    // DISPLAY INTERESTS
    // ==========================================

    private void renderInterests() {

        renderOptions(
                availableInterests,
                selectedInterests,
                interestsGroup,
                interestsSearch,
                interestsCount,
                interestsToggle,
                showAllInterests
        );
    }

    // ==========================================
    // RENDER SEARCHABLE CHIPS
    // ==========================================

    private void renderOptions(
            List<String> options,
            LinkedHashSet<String> selected,
            ChipGroup chipGroup,
            EditText searchField,
            TextView counter,
            Button toggleButton,
            boolean showAll) {

        chipGroup.removeAllViews();

        String query =
                searchField.getText()
                        .toString()
                        .toLowerCase(Locale.ROOT)
                        .trim();

        ArrayList<String> visibleOptions =
                new ArrayList<>();

        final int compactLimit = 12;

        // KEEP SELECTED OPTIONS VISIBLE

        if (query.isEmpty() && !showAll) {

            for (String item : options) {

                if (selected.contains(item)) {
                    visibleOptions.add(item);
                }
            }
        }

        // FILTER AVAILABLE OPTIONS

        for (String item : options) {

            if (!item.toLowerCase(Locale.ROOT)
                    .contains(query)) {
                continue;
            }

            if (visibleOptions.contains(item)) {
                continue;
            }

            if (query.isEmpty()
                    && !showAll
                    && visibleOptions.size() >= compactLimit) {
                break;
            }

            visibleOptions.add(item);
        }

        // GENERATE SELECTABLE CHIPS

        for (String item : visibleOptions) {

            Chip chip = new Chip(this);

            chip.setText(item);
            chip.setCheckable(true);

            boolean isSelected =
                    selected.contains(item);

            chip.setChecked(isSelected);
            chip.setCheckedIconVisible(true);

            chip.setTextSize(12);

            chip.setChipCornerRadius(dp(30));
            chip.setChipStrokeWidth(dp(1));

            styleChip(chip, isSelected);

            chip.setOnClickListener(v -> {

                if (chip.isChecked()) {

                    selected.add(item);

                } else {

                    selected.remove(item);
                }

                if (selected == selectedSkills) {

                    renderSkills();

                } else {

                    renderInterests();
                }
            });

            chipGroup.addView(chip);
        }

        // UPDATE COUNTER

        counter.setText(
                selected.size() +
                        " SELECTED · " +
                        options.size() +
                        " AVAILABLE"
        );

        // SHOW OR HIDE VIEW ALL BUTTON

        toggleButton.setVisibility(
                query.isEmpty()
                        ? View.VISIBLE
                        : View.GONE
        );

        toggleButton.setText(
                showAll
                        ? "Show fewer options"
                        : "View all " + options.size() + " options"
        );
    }

    // ==========================================
    // STYLE SELECTION CHIPS
    // ==========================================

    private void styleChip(
            Chip chip,
            boolean selected) {

        int textColor = Color.parseColor(
                selected ? "#75ECC2" : "#93A7AF"
        );

        int backgroundColor = Color.parseColor(
                selected ? "#17362F" : "#14242D"
        );

        int borderColor = Color.parseColor(
                selected ? "#75ECC2" : "#2B414A"
        );

        chip.setTextColor(textColor);

        chip.setChipBackgroundColor(
                ColorStateList.valueOf(backgroundColor)
        );

        chip.setChipStrokeColor(
                ColorStateList.valueOf(borderColor)
        );

        chip.setCheckedIconTint(
                ColorStateList.valueOf(
                        Color.parseColor("#75ECC2")
                )
        );
    }

    // ==========================================
    // DP CONVERSION
    // ==========================================

    private int dp(float value) {

        return (int) (
                value *
                        getResources()
                                .getDisplayMetrics().density
                        + 0.5f
        );
    }

    // ==========================================
    // SUBMIT MATCHING DETAILS
    // ==========================================

    private void submitDetails() {

        // VALIDATE SKILLS

        if (selectedSkills.isEmpty()) {

            Toast.makeText(
                    this,
                    "Please select at least one skill.",
                    Toast.LENGTH_SHORT
            ).show();

            skillsSearch.requestFocus();
            return;
        }

        // VALIDATE INTERESTS

        if (selectedInterests.isEmpty()) {

            Toast.makeText(
                    this,
                    "Please select at least one career interest.",
                    Toast.LENGTH_SHORT
            ).show();

            interestsSearch.requestFocus();
            return;
        }

        // COLLECT USER DETAILS

        int yearLevel =
                yearSpinner.getSelectedItemPosition() + 1;

        int availableMonths =
                monthsSpinner.getSelectedItemPosition() + 1;

        String name = "Guest";

        // SELECT DESTINATION

        Intent next;

        if ("DISCOVERY".equals(selectedMode)) {

            next = new Intent(
                    this,
                    DiscoveryResultsActivity.class
            );

        } else {

            next = new Intent(
                    this,
                    InternshipSelectionActivity.class
            );
        }

        // PASS DETAILS TO EXISTING MATCHING FLOW

        next.putExtra(
                "STUDENT_NAME",
                name
        );

        next.putExtra(
                "YEAR_LEVEL",
                yearLevel
        );

        next.putExtra(
                "DURATION",
                availableMonths
        );

        next.putStringArrayListExtra(
                "SKILLS",
                new ArrayList<>(selectedSkills)
        );

        next.putStringArrayListExtra(
                "INTERESTS",
                new ArrayList<>(selectedInterests)
        );

        startActivity(next);
    }
}
