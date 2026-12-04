package com.example.cs_path_draft;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs_path_draft.models.Internship;
import com.example.cs_path_draft.models.Student;
import com.example.cs_path_draft.repositories.InternshipRepository;

import java.util.ArrayList;

public class InternshipSelectionActivity
        extends AppCompatActivity {

    private Student student;
    private Internship selectedInternship;

    private InternshipSelectionAdapter adapter;

    private EditText etSearch;
    private TextView tvEmpty;
    private Button btnCheckCompatibility;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_internship_selection
        );

        initializeViews();
        initializeNavigation();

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

        ArrayList<String> skills =
                input.getStringArrayListExtra("SKILLS");

        ArrayList<String> interests =
                input.getStringArrayListExtra("INTERESTS");

        // ======================================
        // VALIDATE EXISTING INTENT DATA
        // ======================================

        if (name == null || name.trim().isEmpty()
                || yearLevel < 1 || yearLevel > 4
                || availableMonths <= 0
                || skills == null || skills.isEmpty()
                || interests == null || interests.isEmpty()) {

            Toast.makeText(
                    this,
                    "Invalid matching details.",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        // ======================================
        // CREATE STUDENT OBJECT
        // ======================================

        student = new Student(
                name,
                skills,
                interests,
                yearLevel,
                availableMonths
        );

        // ======================================
        // LOAD INTERNSHIPS
        // ======================================

        ArrayList<Internship> internships =
                InternshipRepository.getAllInternships();

        adapter = new InternshipSelectionAdapter(
                internships,
                internship -> {

                    selectedInternship = internship;

                    btnCheckCompatibility.setEnabled(true);
                    btnCheckCompatibility.setAlpha(1f);
                }
        );

        RecyclerView list =
                findViewById(R.id.rvInternshipSelection);

        list.setLayoutManager(
                new LinearLayoutManager(this)
        );

        list.setAdapter(adapter);

        // Keep action disabled until selection
        btnCheckCompatibility.setEnabled(false);
        btnCheckCompatibility.setAlpha(0.45f);

        updateEmptyState();

        // ======================================
        // SEARCH INTERNSHIPS
        // ======================================

        etSearch.addTextChangedListener(new TextWatcher() {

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

                adapter.filter(s.toString());
                updateEmptyState();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // ======================================
        // OPEN COMPATIBILITY RESULTS
        // ======================================

        btnCheckCompatibility.setOnClickListener(v -> {
            checkCompatibility();
        });
    }

    private void initializeViews() {

        etSearch = findViewById(
                R.id.etSearchInternship
        );

        tvEmpty = findViewById(
                R.id.tvNoInternships
        );

        btnCheckCompatibility = findViewById(
                R.id.btnCheckCompatibility
        );
    }

    private void initializeNavigation() {

        findViewById(R.id.btnBack)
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
    }

    private void updateEmptyState() {

        tvEmpty.setVisibility(
                adapter.getItemCount() == 0
                        ? View.VISIBLE
                        : View.GONE
        );
    }

    private void checkCompatibility() {

        if (selectedInternship == null || student == null) {

            Toast.makeText(
                    this,
                    "Please select an internship first.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Intent next = new Intent(
                this,
                InternshipMatchingResultsActivity.class
        );

        // Selected internship
        next.putExtra(
                "INTERNSHIP_ID",
                selectedInternship.getId()
        );

        // Existing Student Intent contract
        next.putExtra(
                "STUDENT_NAME",
                student.getName()
        );

        next.putExtra(
                "YEAR_LEVEL",
                student.getYearLevel()
        );

        next.putExtra(
                "DURATION",
                student.getAvailableMonths()
        );

        next.putStringArrayListExtra(
                "SKILLS",
                student.getSkills()
        );

        next.putStringArrayListExtra(
                "INTERESTS",
                student.getInterests()
        );

        startActivity(next);
    }
}
