package com.example.cs_path_draft;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs_path_draft.models.Internship;
import com.example.cs_path_draft.models.Student;
import com.example.cs_path_draft.repositories.InternshipRepository;

import java.util.ArrayList;

public class InternshipSelectionActivity extends AppCompatActivity {

    private Student student;
    private Internship selectedInternship;
    private InternshipSelectionAdapter adapter;

    private EditText etSearch;
    private TextView tvEmpty;
    private TextView tvInternshipCount;
    private Button btnCheckCompatibility;
    private Button btnToggleFilters;
    private Button btnResetFilters;
    private View cardFilters;
    private Spinner spFilterYear;
    private Spinner spFilterDuration;
    private Spinner spSortBy;
    private int totalInternships;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internship_selection);

        initializeViews();
        initializeNavigation();

        Intent input = getIntent();
        String name = input.getStringExtra("STUDENT_NAME");
        int yearLevel = input.getIntExtra("YEAR_LEVEL", 0);
        int availableMonths = input.getIntExtra("DURATION", 0);
        ArrayList<String> skills = input.getStringArrayListExtra("SKILLS");
        ArrayList<String> interests = input.getStringArrayListExtra("INTERESTS");

        if (name == null || name.trim().isEmpty()
                || yearLevel < 1 || yearLevel > 4
                || availableMonths <= 0
                || skills == null || skills.isEmpty()
                || interests == null || interests.isEmpty()) {
            Toast.makeText(this, "Invalid matching details.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        student = new Student(name, skills, interests, yearLevel, availableMonths);

        ArrayList<Internship> internships = InternshipRepository.getAllInternships();
        totalInternships = internships.size();

        adapter = new InternshipSelectionAdapter(internships, internship -> {
            selectedInternship = internship;
            btnCheckCompatibility.setEnabled(internship != null);
            btnCheckCompatibility.setAlpha(internship != null ? 1f : 0.45f);
        });

        RecyclerView list = findViewById(R.id.rvInternshipSelection);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);

        btnCheckCompatibility.setEnabled(false);
        btnCheckCompatibility.setAlpha(0.45f);

        setupFilters();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilters();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        btnCheckCompatibility.setOnClickListener(v -> checkCompatibility());
        applyFilters();
    }

    private void initializeViews() {
        etSearch = findViewById(R.id.etSearchInternship);
        tvEmpty = findViewById(R.id.tvNoInternships);
        tvInternshipCount = findViewById(R.id.tvInternshipCount);
        btnCheckCompatibility = findViewById(R.id.btnCheckCompatibility);
        btnToggleFilters = findViewById(R.id.btnToggleFilters);
        btnResetFilters = findViewById(R.id.btnResetFilters);
        cardFilters = findViewById(R.id.cardFilters);
        spFilterYear = findViewById(R.id.spFilterYear);
        spFilterDuration = findViewById(R.id.spFilterDuration);
        spSortBy = findViewById(R.id.spSortBy);
    }

    private void initializeNavigation() {
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnHome).setOnClickListener(v -> {
            Intent home = new Intent(this, MainActivity.class);
            home.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(home);
        });
    }

    private void setupFilters() {
        spFilterYear.setAdapter(createFilterAdapter(new String[]{
                "All year levels", "Up to Year 1", "Up to Year 2", "Up to Year 3", "Up to Year 4"
        }));

        spFilterDuration.setAdapter(createFilterAdapter(new String[]{
                "Any duration", "Up to 2 months", "Up to 3 months",
                "Up to 4 months", "Up to 5 months", "Up to 6 months"
        }));

        spSortBy.setAdapter(createFilterAdapter(new String[]{
                "Default order", "Title A–Z", "Shortest duration first"
        }));

        AdapterView.OnItemSelectedListener onFilterChange = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyFilters();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };

        spFilterYear.setOnItemSelectedListener(onFilterChange);
        spFilterDuration.setOnItemSelectedListener(onFilterChange);
        spSortBy.setOnItemSelectedListener(onFilterChange);

        btnToggleFilters.setOnClickListener(v -> {
            boolean open = cardFilters.getVisibility() != View.VISIBLE;
            cardFilters.setVisibility(open ? View.VISIBLE : View.GONE);
            btnToggleFilters.setText(open ? "Hide filters" : "Filters & sort");
        });

        btnResetFilters.setOnClickListener(v -> {
            spFilterYear.setSelection(0);
            spFilterDuration.setSelection(0);
            spSortBy.setSelection(0);
            etSearch.setText("");
            applyFilters();
        });
    }

    private ArrayAdapter<String> createFilterAdapter(String[] options) {
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this, android.R.layout.simple_spinner_item, options) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getView(position, convertView, parent);
                view.setTextColor(Color.parseColor("#F0F7F7"));
                view.setTextSize(13);
                view.setSingleLine(true);
                return view;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return adapter;
    }

    private void applyFilters() {
        if (adapter == null) {
            return;
        }

        int maxYear = spFilterYear.getSelectedItemPosition();
        int durationPosition = spFilterDuration.getSelectedItemPosition();
        int maxDuration = durationPosition == 0 ? 0 : durationPosition + 1;
        int sortMode = spSortBy.getSelectedItemPosition();

        adapter.filter(etSearch.getText().toString(), maxYear, maxDuration, sortMode);
        updateEmptyState();
    }

    private void updateEmptyState() {
        int visible = adapter.getItemCount();
        tvEmpty.setVisibility(visible == 0 ? View.VISIBLE : View.GONE);
        tvInternshipCount.setText("Showing " + visible + " of " + totalInternships + " internships");
    }

    private void checkCompatibility() {
        if (selectedInternship == null || student == null) {
            Toast.makeText(this, "Please select an internship first.", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent next = new Intent(this, InternshipMatchingResultsActivity.class);
        next.putExtra("INTERNSHIP_ID", selectedInternship.getId());
        next.putExtra("STUDENT_NAME", student.getName());
        next.putExtra("YEAR_LEVEL", student.getYearLevel());
        next.putExtra("DURATION", student.getAvailableMonths());
        next.putStringArrayListExtra("SKILLS", student.getSkills());
        next.putStringArrayListExtra("INTERESTS", student.getInterests());
        startActivity(next);
    }
}
