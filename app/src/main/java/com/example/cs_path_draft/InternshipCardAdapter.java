package com.example.cs_path_draft;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs_path_draft.models.Internship;
import com.example.cs_path_draft.models.MatchResult;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.List;

public class InternshipCardAdapter
        extends RecyclerView.Adapter<InternshipCardAdapter.CardHolder> {

    private final List<MatchResult> matches;

    private final boolean[] expandedCards;

    public InternshipCardAdapter(
            List<MatchResult> matches) {

        this.matches = matches;

        this.expandedCards =
                new boolean[matches.size()];
    }

    @NonNull
    @Override
    public CardHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(
                parent.getContext()
        ).inflate(
                R.layout.item_internship_card,
                parent,
                false
        );

        return new CardHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CardHolder holder,
            int position) {

        MatchResult result =
                matches.get(position);

        Internship internship =
                result.getInternship();

        holder.title.setText(
                internship.getTitle()
        );

        holder.company.setText(
                internship.getCompany() +
                        " · " +
                        internship.getDuration() +
                        " months"
        );

        holder.description.setText(
                internship.getDescription()
        );

        boolean eligible =
                result.isEligible();

        if (eligible) {

            holder.status.setText(
                    "✓ Eligible by year level"
            );

        } else {

            holder.status.setText(
                    "Year " + internship.getMinYearLevel() + "+ required"
            );
        }

        styleStatusBadge(
                holder.status,
                eligible
        );

        holder.scoreRing.setScore(
                result.getCompatibilityScore()
        );

        int matchedCount =
                result.getMatchedSkills().size();

        int requiredCount =
                internship.getRequiredSkills().size();

        holder.skillCount.setText(
                matchedCount +
                        " of " +
                        requiredCount +
                        " skills matched"
        );

        renderMatchedSkills(
                holder,
                result.getMatchedSkills()
        );

        renderMissingSkills(
                holder,
                result.getMissingSkills()
        );

        if (eligible) {
            holder.eligibilityNotes.setText(
                    "You meet the minimum year-level requirement."
            );
        } else {
            holder.eligibilityNotes.setText(
                    "This internship requires at least Year " +
                            internship.getMinYearLevel() + "."
            );
        }

        setExpanded(
                holder,
                expandedCards[position],
                false
        );

        holder.learnMore.setOnClickListener(v -> {

            int currentPosition =
                    holder.getBindingAdapterPosition();

            if (currentPosition ==
                    RecyclerView.NO_POSITION) {
                return;
            }

            boolean expanding =
                    !expandedCards[currentPosition];

            expandedCards[currentPosition] =
                    expanding;

            setExpanded(
                    holder,
                    expanding,
                    true
            );
        });
    }

    private void styleStatusBadge(
            TextView status,
            boolean eligible) {

        int backgroundColor =
                Color.parseColor(
                        eligible
                                ? "#193B32"
                                : "#403328"
                );

        int textColor =
                Color.parseColor(
                        eligible
                                ? "#75ECC2"
                                : "#FFBE83"
                );

        GradientDrawable badge =
                new GradientDrawable();

        badge.setShape(
                GradientDrawable.RECTANGLE
        );

        badge.setColor(backgroundColor);

        badge.setCornerRadius(
                dp(status, 9)
        );

        status.setBackground(badge);

        status.setTextColor(textColor);
    }

    private void renderMatchedSkills(
            CardHolder holder,
            List<String> skills) {

        holder.matchedChips.removeAllViews();

        if (skills == null
                || skills.isEmpty()) {

            holder.matchedChips.setVisibility(
                    View.GONE
            );

            holder.matchedEmpty.setVisibility(
                    View.VISIBLE
            );

            return;
        }

        holder.matchedChips.setVisibility(
                View.VISIBLE
        );

        holder.matchedEmpty.setVisibility(
                View.GONE
        );

        for (String skill : skills) {

            Chip chip = new Chip(
                    holder.itemView.getContext()
            );

            chip.setText("✓ " + skill);

            chip.setCheckable(false);
            chip.setClickable(false);

            chip.setCloseIconVisible(false);
            chip.setCheckedIconVisible(false);

            chip.setTextSize(12);

            chip.setTextColor(
                    Color.parseColor("#B5EAD5")
            );

            chip.setChipBackgroundColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#25453E")
                    )
            );

            chip.setChipStrokeColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#477766")
                    )
            );

            chip.setChipStrokeWidth(
                    dp(holder.itemView, 1)
            );

            chip.setChipCornerRadius(
                    dp(holder.itemView, 40)
            );

            chip.setChipMinHeight(
                    dp(holder.itemView, 34)
            );

            holder.matchedChips.addView(chip);
        }
    }

    private void renderMissingSkills(
            CardHolder holder,
            List<String> skills) {

        holder.missingChips.removeAllViews();

        if (skills == null
                || skills.isEmpty()) {

            holder.missingChips.setVisibility(
                    View.GONE
            );

            holder.missingEmpty.setVisibility(
                    View.VISIBLE
            );

            return;
        }

        holder.missingChips.setVisibility(
                View.VISIBLE
        );

        holder.missingEmpty.setVisibility(
                View.GONE
        );

        for (String skill : skills) {

            Chip chip = new Chip(
                    holder.itemView.getContext()
            );

            chip.setText("+ " + skill);

            chip.setCheckable(false);
            chip.setClickable(false);

            chip.setCloseIconVisible(false);
            chip.setCheckedIconVisible(false);

            chip.setTextSize(12);

            chip.setTextColor(
                    Color.parseColor("#FFD3A8")
            );

            chip.setChipBackgroundColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#403329")
                    )
            );

            chip.setChipStrokeColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#866344")
                    )
            );

            chip.setChipStrokeWidth(
                    dp(holder.itemView, 1)
            );

            chip.setChipCornerRadius(
                    dp(holder.itemView, 40)
            );

            chip.setChipMinHeight(
                    dp(holder.itemView, 34)
            );

            holder.missingChips.addView(chip);
        }
    }

    private void setExpanded(
            CardHolder holder,
            boolean expanded,
            boolean animate) {

        holder.details.animate().cancel();
        holder.arrow.animate().cancel();

        holder.learnMoreLabel.setText(
                expanded
                        ? "Hide role details"
                        : "Learn more about this role"
        );

        if (expanded) {

            holder.details.setVisibility(
                    View.VISIBLE
            );

            if (animate) {

                holder.details.setAlpha(0f);

                holder.details.animate()
                        .alpha(1f)
                        .setDuration(220)
                        .start();

                holder.arrow.animate()
                        .rotation(90f)
                        .setDuration(180)
                        .start();

                holder.cardScroll.post(() -> {

                    holder.cardScroll.smoothScrollBy(
                            0,
                            dp(holder.itemView, 90)
                    );
                });

            } else {

                holder.details.setAlpha(1f);
                holder.arrow.setRotation(90f);
            }

        } else {

            holder.details.setVisibility(
                    View.GONE
            );

            holder.details.setAlpha(1f);

            if (animate) {

                holder.arrow.animate()
                        .rotation(0f)
                        .setDuration(180)
                        .start();

                holder.cardScroll.smoothScrollTo(
                        0,
                        0
                );

            } else {

                holder.arrow.setRotation(0f);
            }
        }
    }

    private int dp(
            View view,
            float value) {

        return (int) (
                value *
                        view.getResources()
                                .getDisplayMetrics().density
                        + 0.5f
        );
    }

    @Override
    public int getItemCount() {

        return matches.size();
    }

    static class CardHolder
            extends RecyclerView.ViewHolder {

        TextView title;
        TextView company;
        TextView status;
        TextView description;

        TextView skillCount;
        ScoreRingView scoreRing;

        ChipGroup matchedChips;
        TextView matchedEmpty;

        ChipGroup missingChips;
        TextView missingEmpty;

        TextView eligibilityNotes;

        View learnMore;
        View details;

        TextView learnMoreLabel;
        ImageView arrow;

        NestedScrollView cardScroll;

        CardHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(
                    R.id.tvInternshipTitle
            );

            company = itemView.findViewById(
                    R.id.tvCompany
            );

            status = itemView.findViewById(
                    R.id.tvCardStatus
            );

            description = itemView.findViewById(
                    R.id.tvDescription
            );

            skillCount = itemView.findViewById(
                    R.id.tvSkillCount
            );

            scoreRing = itemView.findViewById(
                    R.id.ringCompatibility
            );

            matchedChips = itemView.findViewById(
                    R.id.chipGroupMatchedSkills
            );

            matchedEmpty = itemView.findViewById(
                    R.id.tvMatchedEmpty
            );

            missingChips = itemView.findViewById(
                    R.id.chipGroupMissingSkills
            );

            missingEmpty = itemView.findViewById(
                    R.id.tvMissingEmpty
            );

            eligibilityNotes = itemView.findViewById(
                    R.id.tvEligibilityNotes
            );

            learnMore = itemView.findViewById(
                    R.id.btnLearnMore
            );

            learnMoreLabel = itemView.findViewById(
                    R.id.tvLearnMoreLabel
            );

            arrow = itemView.findViewById(
                    R.id.ivLearnMoreArrow
            );

            details = itemView.findViewById(
                    R.id.layoutDetails
            );

            cardScroll = itemView.findViewById(
                    R.id.cardScrollView
            );
        }
    }
}
