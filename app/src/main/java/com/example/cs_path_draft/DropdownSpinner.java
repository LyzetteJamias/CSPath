package com.example.cs_path_draft;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatSpinner;

public class DropdownSpinner extends AppCompatSpinner {

    // ==========================================
    // DROPDOWN CONFIGURATION
    // ==========================================

    private static final int POPUP_VISIBLE_ROWS = 5;
    private static final int ROW_HEIGHT_DP = 51;
    private static final int ROW_SPACING_DP = 2;
    private static final int POPUP_PADDING_DP = 7;

    // ==========================================
    // V4 COLOR PALETTE
    // ==========================================

    private static final int POPUP_COLOR =
            Color.rgb(248, 251, 250);

    private static final int POPUP_BORDER =
            Color.rgb(211, 226, 222);

    private static final int SELECTED_COLOR =
            Color.rgb(224, 235, 231);

    private static final int PRESSED_COLOR =
            Color.rgb(198, 224, 215);

    private static final int TEXT_COLOR =
            Color.rgb(24, 44, 47);

    private static final int CHECK_COLOR =
            Color.rgb(26, 123, 93);

    private PopupWindow dropdownPopup;

    // ==========================================
    // CONSTRUCTORS
    // ==========================================

    public DropdownSpinner(Context context) {
        super(context);
    }

    public DropdownSpinner(
            Context context,
            AttributeSet attrs) {

        super(context, attrs);
    }

    public DropdownSpinner(
            Context context,
            AttributeSet attrs,
            int defStyleAttr) {

        super(context, attrs, defStyleAttr);
    }

    // ==========================================
    // HANDLE DROPDOWN TOUCH EVENTS
    // ==========================================

    @Override
    public boolean onTouchEvent(MotionEvent event) {

        if (!isEnabled()) {
            return super.onTouchEvent(event);
        }

        switch (event.getActionMasked()) {

            case MotionEvent.ACTION_DOWN:

                setPressed(true);
                return true;

            case MotionEvent.ACTION_UP:

                setPressed(false);
                performClick();
                return true;

            case MotionEvent.ACTION_CANCEL:

                setPressed(false);
                return true;

            default:
                return true;
        }
    }

    // ==========================================
    // OPEN OR CLOSE CUSTOM DROPDOWN
    // ==========================================

    @Override
    public boolean performClick() {

        if (!isEnabled()) {
            return false;
        }

        if (dropdownPopup != null
                && dropdownPopup.isShowing()) {

            dropdownPopup.dismiss();

        } else {

            showStyledDropdown();
        }

        return true;
    }

    // ==========================================
    // GENERATE CUSTOM POPUP
    // ==========================================

    private void showStyledDropdown() {

        SpinnerAdapter adapter = getAdapter();

        if (adapter == null
                || adapter.getCount() == 0
                || getWidth() <= 0) {

            return;
        }

        int count = adapter.getCount();

        int selectedPosition =
                getSelectedItemPosition();

        Context context = getContext();

        // ======================================
        // CREATE OPTIONS CONTAINER
        // ======================================

        LinearLayout optionList =
                new LinearLayout(context);

        optionList.setOrientation(
                LinearLayout.VERTICAL
        );

        optionList.setPadding(
                dp(POPUP_PADDING_DP),
                dp(POPUP_PADDING_DP),
                dp(POPUP_PADDING_DP),
                dp(POPUP_PADDING_DP)
        );

        // ======================================
        // GENERATE EVERY OPTION
        // ======================================

        for (int index = 0; index < count; index++) {

            final int optionIndex = index;

            boolean selected =
                    index == selectedPosition;

            // CREATE OPTION ROW

            LinearLayout optionRow =
                    new LinearLayout(context);

            optionRow.setOrientation(
                    LinearLayout.HORIZONTAL
            );

            optionRow.setGravity(
                    Gravity.CENTER_VERTICAL
            );

            optionRow.setPadding(
                    dp(13),
                    0,
                    dp(12),
                    0
            );

            optionRow.setClickable(true);
            optionRow.setFocusable(true);

            // ==================================
            // OPTION BACKGROUND
            // ==================================

            GradientDrawable rowBackground =
                    roundedBackground(
                            selected
                                    ? SELECTED_COLOR
                                    : Color.TRANSPARENT,
                            11,
                            0,
                            Color.TRANSPARENT
                    );

            optionRow.setBackground(
                    new RippleDrawable(
                            ColorStateList.valueOf(
                                    PRESSED_COLOR
                            ),
                            rowBackground,
                            null
                    )
            );

            // ==================================
            // OPTION TEXT
            // ==================================

            TextView label =
                    new TextView(context);

            label.setText(
                    String.valueOf(
                            adapter.getItem(index)
                    )
            );

            label.setTextColor(
                    TEXT_COLOR
            );

            label.setTextSize(
                    TypedValue.COMPLEX_UNIT_SP,
                    14
            );

            label.setSingleLine(true);

            label.setEllipsize(
                    TextUtils.TruncateAt.END
            );

            if (selected) {

                label.setTypeface(
                        null,
                        Typeface.BOLD
                );
            }

            LinearLayout.LayoutParams labelParams =
                    new LinearLayout.LayoutParams(
                            0,
                            ViewGroup.LayoutParams.WRAP_CONTENT,
                            1f
                    );

            optionRow.addView(
                    label,
                    labelParams
            );

            // ==================================
            // CHECKMARK FOR SELECTED OPTION
            // ==================================

            if (selected) {

                TextView tick =
                        new TextView(context);

                tick.setText("✓");

                tick.setTextColor(
                        CHECK_COLOR
                );

                tick.setTextSize(
                        TypedValue.COMPLEX_UNIT_SP,
                        16
                );

                tick.setContentDescription(
                        "Selected"
                );

                optionRow.addView(tick);
            }

            // ==================================
            // ACCESSIBILITY
            // ==================================

            optionRow.setContentDescription(
                    label.getText() +
                            (selected
                                    ? ", selected"
                                    : "")
            );

            // ==================================
            // SELECT AN OPTION
            // ==================================

            optionRow.setOnClickListener(v -> {

                // Update the actual Spinner value.
                setSelection(optionIndex);

                // Close the popup.
                if (dropdownPopup != null) {
                    dropdownPopup.dismiss();
                }
            });

            // ==================================
            // ADD ROW TO LIST
            // ==================================

            LinearLayout.LayoutParams rowParams =
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            dp(ROW_HEIGHT_DP)
                    );

            rowParams.bottomMargin =
                    dp(ROW_SPACING_DP);

            optionList.addView(
                    optionRow,
                    rowParams
            );
        }

        // ==========================================
        // SCROLLABLE OPTIONS LIST
        // ==========================================

        ScrollView scrollView =
                new ScrollView(context);

        scrollView.setFillViewport(false);

        scrollView.setVerticalScrollBarEnabled(
                count > POPUP_VISIBLE_ROWS
        );

        scrollView.setScrollbarFadingEnabled(true);

        scrollView.setSmoothScrollingEnabled(true);

        scrollView.addView(
                optionList,
                new ScrollView.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                )
        );

        // ==========================================
        // ROUNDED POPUP BACKGROUND
        // ==========================================

        FrameLayout popupRoot =
                new FrameLayout(context);

        popupRoot.setBackground(
                roundedBackground(
                        POPUP_COLOR,
                        17,
                        1,
                        POPUP_BORDER
                )
        );

        popupRoot.setClipToOutline(true);

        popupRoot.addView(
                scrollView,
                new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                )
        );

        // ==========================================
        // POPUP HEIGHT
        // ==========================================

        // Year level: show all 4 rows.
        // Available months: show up to 5 rows,
        // then allow scrolling through 24 months.

        int visibleRows =
                Math.min(
                        count,
                        POPUP_VISIBLE_ROWS
                );

        int desiredHeight = dp(
                POPUP_PADDING_DP * 2
                        + visibleRows
                        * (ROW_HEIGHT_DP + ROW_SPACING_DP)
        );

        int maxHeight = Math.round(
                getResources()
                        .getDisplayMetrics()
                        .heightPixels * 0.45f
        );

        int popupHeight =
                Math.min(
                        desiredHeight,
                        maxHeight
                );

        // ==========================================
        // CREATE POPUP WINDOW
        // ==========================================

        dropdownPopup =
                new PopupWindow(
                        popupRoot,
                        getWidth(),
                        popupHeight,
                        true
                );

        dropdownPopup.setBackgroundDrawable(
                new ColorDrawable(
                        Color.TRANSPARENT
                )
        );

        dropdownPopup.setOutsideTouchable(true);

        dropdownPopup.setElevation(
                dp(12)
        );

        dropdownPopup.setInputMethodMode(
                PopupWindow.INPUT_METHOD_NOT_NEEDED
        );

        dropdownPopup.setOnDismissListener(
                () -> setPressed(false)
        );

        // Show under the dropdown field.
        // Android may reposition it if the
        // available space is insufficient.

        dropdownPopup.showAsDropDown(
                this,
                0,
                dp(7),
                Gravity.START
        );

        // ==========================================
        // AUTO-SCROLL TO SELECTED MONTH
        // ==========================================

        if (count > POPUP_VISIBLE_ROWS
                && selectedPosition > 0) {

            scrollView.post(() -> {

                int scrollPosition =
                        Math.max(
                                0,
                                selectedPosition - 1
                        );

                scrollView.scrollTo(
                        0,
                        scrollPosition
                                * dp(
                                ROW_HEIGHT_DP
                                        + ROW_SPACING_DP
                        )
                );
            });
        }
    }

    // ==========================================
    // CREATE ROUNDED BACKGROUNDS
    // ==========================================

    private GradientDrawable roundedBackground(
            int fill,
            int radiusDp,
            int strokeWidthDp,
            int strokeColor) {

        GradientDrawable drawable =
                new GradientDrawable();

        drawable.setShape(
                GradientDrawable.RECTANGLE
        );

        drawable.setColor(fill);

        drawable.setCornerRadius(
                dp(radiusDp)
        );

        if (strokeWidthDp > 0) {

            drawable.setStroke(
                    dp(strokeWidthDp),
                    strokeColor
            );
        }

        return drawable;
    }

    // ==========================================
    // DP TO PIXELS
    // ==========================================

    private int dp(float value) {

        return Math.round(
                value *
                        getResources()
                                .getDisplayMetrics()
                                .density
        );
    }

    // ==========================================
    // CLEAN UP POPUP
    // ==========================================

    @Override
    protected void onDetachedFromWindow() {

        if (dropdownPopup != null
                && dropdownPopup.isShowing()) {

            dropdownPopup.dismiss();
        }

        super.onDetachedFromWindow();
    }
}
