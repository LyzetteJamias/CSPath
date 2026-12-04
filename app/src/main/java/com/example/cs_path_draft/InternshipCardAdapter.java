
package com.example.cs_path_draft;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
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

    // ==========================================
    // DATA
    // ==========================================

    private final List<MatchResult> matches;

    private final boolean[] expandedCards;

    public InternshipCardAdapter(
            List<MatchResult> matches) {

        this.matches = matches;

        this.expandedCards =
                new boolean[matches.size()];
    }

    // ==========================================
    // CREATE CARD VIEW
    // ==========================================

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

    // ==========================================
    // BIND INTERNSHIP DATA
    // ==========================================

    @Override
    public void onBindViewHolder(
            @NonNull CardHolder holder,
            int position) {

        MatchResult result =
                matches.get(position);

        Internship internship =
                result.getInternship();

        // ======================================
        // INTERNSHIP INFORMATION
        // ======================================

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

        // ======================================
        // ELIGIBILITY STATUS
        // ======================================

        boolean eligible =
                result.isEligible();

        if (eligible) {

            holder.status.setText(
                    "✓ Eligible by year level"
            );

        } else {

            holder.status.setText(
                    "Year-level requirement not met"
            );
        }

        styleStatusBadge(
                holder.status,
                eligible
        );

        // ======================================
        // ACTUAL COMPATIBILITY SCORE
        // ======================================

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

        holder.compatibility.setText(
                "70% skills · 30% interests"
        );

        // ======================================
        // MATCHED SKILLS - GREEN CHIPS
        // ======================================

        renderMatchedSkills(
                holder,
                result.getMatchedSkills()
        );

        // ======================================
        // MISSING SKILLS - AMBER CHIPS
        // ======================================

        renderMissingSkills(
                holder,
                result.getMissingSkills()
        );

        // ======================================
        // ELIGIBILITY NOTES
        // ======================================

        if (eligible) {

            holder.eligibilityNotes.setText(
                    "You meet the minimum " +
                            "year-level requirement."
            );

        } else if (
                result.getEligibilityIssues() != null
                        && !result.getEligibilityIssues().isEmpty()) {

            holder.eligibilityNotes.setText(
                    TextUtils.join(
                            "\n",
                            result.getEligibilityIssues()
                    )
            );

        } else {

            holder.eligibilityNotes.setText(
                    "You do not meet the minimum " +
                            "year-level requirement."
            );
        }

        // ======================================
        // RESTORE EXPANDED STATE
        // ======================================

        setExpanded(
                holder,
                expandedCards[position],
                false
        );

        // ======================================
        // LEARN MORE BUTTON
        // ======================================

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

    // ==========================================
    // STYLE ELIGIBILITY BADGE
    // ==========================================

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

    // ==========================================
    // DISPLAY MATCHED SKILLS AS GREEN CHIPS
    // ==========================================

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

            // Checkmark means skill already acquired
            chip.setText("✓ " + skill);

            chip.setCheckable(false);
            chip.setClickable(false);

            chip.setCloseIconVisible(false);
            chip.setCheckedIconVisible(false);

            chip.setTextSize(12);

            // Mint text
            chip.setTextColor(
                    Color.parseColor("#B5EAD5")
            );

            // Green background
            chip.setChipBackgroundColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#25453E")
                    )
            );

            // Green outline
            chip.setChipStrokeColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#477766")
                    )
            );

            chip.setChipStrokeWidth(
                    dp(holder.itemView, 1)
            );

            // Rounded shape
            chip.setChipCornerRadius(
                    dp(holder.itemView, 40)
            );

            chip.setChipMinHeight(
                    dp(holder.itemView, 34)
            );

            holder.matchedChips.addView(chip);
        }
    }

    // ==========================================
    // DISPLAY MISSING SKILLS AS AMBER CHIPS
    // ==========================================

    private void renderMissingSkills(
            CardHolder holder,
            List<String> skills) {

        holder.missingChips.removeAllViews();

        // ======================================
        // NO MISSING SKILLS
        // ======================================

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

        // ======================================
        // GENERATE MISSING SKILL CHIPS
        // ======================================

        for (String skill : skills) {

            Chip chip = new Chip(
                    holder.itemView.getContext()
            );

            // Plus sign indicates skill to develop
            chip.setText("+ " + skill);

            chip.setCheckable(false);
            chip.setClickable(false);

            chip.setCloseIconVisible(false);
            chip.setCheckedIconVisible(false);

            chip.setTextSize(12);

            // Amber text
            chip.setTextColor(
                    Color.parseColor("#FFD3A8")
            );

            // Dark amber background
            chip.setChipBackgroundColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#403329")
                    )
            );

            // Amber outline
            chip.setChipStrokeColor(
                    ColorStateList.valueOf(
                            Color.parseColor("#866344")
                    )
            );

            chip.setChipStrokeWidth(
                    dp(holder.itemView, 1)
            );

            // Rounded pill shape
            chip.setChipCornerRadius(
                    dp(holder.itemView, 40)
            );

            chip.setChipMinHeight(
                    dp(holder.itemView, 34)
            );

            holder.missingChips.addView(chip);
        }
    }

    // ==========================================
    // EXPAND / COLLAPSE CARD
    // ==========================================

    private void setExpanded(
            CardHolder holder,
            boolean expanded,
            boolean animate) {

        // Stop previous animations
        holder.details.animate().cancel();
        holder.arrow.animate().cancel();

        // Update link label
        holder.learnMoreLabel.setText(
                expanded
                        ? "Hide role details"
                        : "Learn more about this role"
        );

        if (expanded) {

            // ==================================
            // EXPAND CARD DETAILS
            // ==================================

            holder.details.setVisibility(
                    View.VISIBLE
            );

            if (animate) {

                // Fade in description and skill chips
                holder.details.setAlpha(0f);

                holder.details.animate()
                        .alpha(1f)
                        .setDuration(220)
                        .start();

                // Rotate arrow down
                holder.arrow.animate()
                        .rotation(90f)
                        .setDuration(180)
                        .start();

                // Scroll inside the card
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

            // ==================================
            // COLLAPSE CARD DETAILS
            // ==================================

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

    // ==========================================
    // CONVERT DP TO PIXELS
    // ==========================================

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

    // ==========================================
    // GET NUMBER OF INTERNSHIP CARDS
    // ==========================================

    @Override
    public int getItemCount() {

        return matches.size();
    }

    // ==========================================
    // VIEW HOLDER
    // ==========================================

    static class CardHolder
            extends RecyclerView.ViewHolder {

        // Internship information
        TextView title;
        TextView company;
        TextView status;
        TextView description;

        // Compatibility
        TextView skillCount;
        TextView compatibility;
        ScoreRingView scoreRing;

        // Matched skills
        ChipGroup matchedChips;
        TextView matchedEmpty;

        // Missing skills
        ChipGroup missingChips;
        TextView missingEmpty;

        // Eligibility explanation
        TextView eligibilityNotes;

        // Expand / collapse
        View learnMore;
        View details;

        TextView learnMoreLabel;
        ImageView arrow;

        NestedScrollView cardScroll;

        CardHolder(@NonNull View itemView) {
            super(itemView);

            // ==================================
            // INTERNSHIP INFORMATION
            // ==================================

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

            // ==================================
            // COMPATIBILITY
            // ==================================

            skillCount = itemView.findViewById(
                    R.id.tvSkillCount
            );

            compatibility = itemView.findViewById(
                    R.id.tvCompatibility
            );

            scoreRing = itemView.findViewById(
                    R.id.ringCompatibility
            );

            // ==================================
            // MATCHED SKILLS
            // ==================================

            matchedChips = itemView.findViewById(
                    R.id.chipGroupMatchedSkills
            );

            matchedEmpty = itemView.findViewById(
                    R.id.tvMatchedEmpty
            );

            // ==================================
            // MISSING SKILLS
            // ==================================

            missingChips = itemView.findViewById(
                    R.id.chipGroupMissingSkills
            );

            missingEmpty = itemView.findViewById(
                    R.id.tvMissingEmpty
            );

            // ==================================
            // ELIGIBILITY NOTES
            // ==================================

            eligibilityNotes = itemView.findViewById(
                    R.id.tvEligibilityNotes
            );

            // ==================================
            // EXPAND / COLLAPSE
            // ==================================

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
