package com.example.cs_path_draft;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs_path_draft.models.Internship;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class InternshipSelectionAdapter
        extends RecyclerView.Adapter<InternshipSelectionAdapter.InternshipHolder> {

    public interface OnInternshipSelectListener {
        void onInternshipSelected(Internship internship);
    }

    private final List<Internship> allInternships;
    private final List<Internship> visibleInternships;
    private final OnInternshipSelectListener listener;
    private int selectedInternshipId = -1;

    public InternshipSelectionAdapter(
            List<Internship> internships,
            OnInternshipSelectListener listener) {
        allInternships = new ArrayList<>(internships);
        visibleInternships = new ArrayList<>(internships);
        this.listener = listener;
    }

    @NonNull
    @Override
    public InternshipHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(
                R.layout.item_internship_option, parent, false);
        return new InternshipHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InternshipHolder holder, int position) {
        Internship internship = visibleInternships.get(position);
        holder.title.setText(internship.getTitle());
        holder.company.setText(internship.getCompany());
        holder.requirements.setText("Year " + internship.getMinYearLevel()
                + "+  ·  " + internship.getDuration() + " months");

        boolean selected = internship.getId() == selectedInternshipId;

        holder.card.setStrokeColor(Color.parseColor(selected ? "#75ECC2" : "#30494D"));
        holder.card.setStrokeWidth(dp(holder.itemView, selected ? 2 : 1));
        holder.card.setCardBackgroundColor(Color.parseColor(selected ? "#1B3737" : "#182D32"));
        holder.selectionStatus.setText(selected ? "●" : "○");
        holder.selectionStatus.setTextColor(Color.parseColor(selected ? "#75ECC2" : "#93A7AF"));
        holder.selectionStatus.setContentDescription(
                selected ? "Selected internship" : "Not selected");

        holder.card.setOnClickListener(v -> {
            selectedInternshipId = internship.getId();
            notifyDataSetChanged();
            if (listener != null) {
                listener.onInternshipSelected(internship);
            }
        });
    }

    public void filter(String searchText, int maxYear, int maxDuration, int sortMode) {
        String query = searchText == null
                ? "" : searchText.trim().toLowerCase(Locale.ROOT);

        visibleInternships.clear();

        for (Internship internship : allInternships) {
            if (maxYear > 0 && internship.getMinYearLevel() > maxYear) {
                continue;
            }

            if (maxDuration > 0 && internship.getDuration() > maxDuration) {
                continue;
            }

            StringBuilder searchable = new StringBuilder();
            searchable.append(internship.getTitle()).append(" ").append(internship.getCompany());

            for (String skill : internship.getRequiredSkills()) {
                searchable.append(" ").append(skill);
            }

            if (searchable.toString().toLowerCase(Locale.ROOT).contains(query)) {
                visibleInternships.add(internship);
            }
        }

        if (sortMode == 1) {
            Collections.sort(visibleInternships,
                    Comparator.comparing(Internship::getTitle, String.CASE_INSENSITIVE_ORDER));
        } else if (sortMode == 2) {
            Collections.sort(visibleInternships,
                    Comparator.comparingInt(Internship::getDuration)
                            .thenComparing(Internship::getTitle, String.CASE_INSENSITIVE_ORDER));
        }

        boolean selectionVisible = false;
        for (Internship internship : visibleInternships) {
            if (internship.getId() == selectedInternshipId) {
                selectionVisible = true;
                break;
            }
        }

        if (!selectionVisible && selectedInternshipId != -1) {
            selectedInternshipId = -1;
            if (listener != null) {
                listener.onInternshipSelected(null);
            }
        }

        notifyDataSetChanged();
    }

    private int dp(View view, float value) {
        return (int) (value * view.getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    public int getItemCount() {
        return visibleInternships.size();
    }

    static class InternshipHolder extends RecyclerView.ViewHolder {
        MaterialCardView card;
        TextView title;
        TextView company;
        TextView requirements;
        TextView selectionStatus;

        InternshipHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.cardInternshipOption);
            title = itemView.findViewById(R.id.tvOptionTitle);
            company = itemView.findViewById(R.id.tvOptionCompany);
            requirements = itemView.findViewById(R.id.tvOptionRequirements);
            selectionStatus = itemView.findViewById(R.id.tvOptionSelected);
        }
    }
}
