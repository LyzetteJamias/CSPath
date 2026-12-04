package com.example.cs_path_draft;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import java.util.Locale;

public class ScoreRingView extends View {

    private final Paint paint =
            new Paint(Paint.ANTI_ALIAS_FLAG);

    private final RectF circle = new RectF();

    private float displayedScore = 0f;

    private ValueAnimator animator;

    public ScoreRingView(Context context) {
        super(context);
    }

    public ScoreRingView(
            Context context,
            AttributeSet attrs) {
        super(context, attrs);
    }

    public ScoreRingView(
            Context context,
            AttributeSet attrs,
            int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    // Receives the ACTUAL compatibility percentage
    // calculated by CSPath's backend.
    public void setScore(double score) {

        float target = (float) Math.max(
                0,
                Math.min(100, score)
        );

        if (animator != null) {
            animator.cancel();
        }

        animator = ValueAnimator.ofFloat(
                0f,
                target
        );

        animator.setDuration(700);

        animator.setInterpolator(
                new DecelerateInterpolator()
        );

        animator.addUpdateListener(animation -> {

            displayedScore =
                    (float) animation.getAnimatedValue();

            invalidate();
        });

        animator.start();

        setContentDescription(
                String.format(
                        Locale.US,
                        "%.1f percent compatibility",
                        target
                )
        );
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();

        float size = Math.min(width, height);

        float centerX = width / 2f;
        float centerY = height / 2f;

        float radius = size * 0.42f;
        float strokeWidth = size * 0.077f;

        circle.set(
                centerX - radius,
                centerY - radius,
                centerX + radius,
                centerY + radius
        );

        // Background circle
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(strokeWidth);
        paint.setColor(
                Color.parseColor("#314C50")
        );

        canvas.drawArc(
                circle, 0, 360, false, paint
        );

        // Animated progress
        paint.setColor(
                Color.parseColor("#75ECC2")
        );

        canvas.drawArc(
                circle,
                -90,
                displayedScore / 100f * 360f,
                false,
                paint
        );

        // Percentage text
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);

        paint.setTypeface(
                android.graphics.Typeface.create(
                        "sans-serif",
                        android.graphics.Typeface.BOLD
                )
        );

        paint.setColor(
                Color.parseColor("#F0F7F7")
        );

        paint.setTextSize(size * 0.215f);

        String scoreText = String.format(
                Locale.US,
                "%.1f%%",
                displayedScore
        );

        canvas.drawText(
                scoreText,
                centerX,
                centerY + size * 0.045f,
                paint
        );

        // Small label below the percentage
        paint.setColor(
                Color.parseColor("#93A7AF")
        );

        paint.setTextSize(size * 0.067f);

        canvas.drawText(
                "MATCH",
                centerX,
                centerY + size * 0.16f,
                paint
        );
    }

    @Override
    protected void onDetachedFromWindow() {

        if (animator != null) {
            animator.cancel();
        }

        super.onDetachedFromWindow();
    }
}

