package com.material3.playground;

import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.text.DecimalFormat;
import java.util.Random;

public class DataVizActivity extends AppCompatActivity {

    private Handler handler;
    private Runnable animatedCardRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_viz);

        setupToolbar();
        setupBadges();
        setupProgressIndicators();
        setupAnimatedCard();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Start the updates when the activity is visible
        handler.post(animatedCardRunnable);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Stop the updates when the activity is not visible to save resources
        handler.removeCallbacks(animatedCardRunnable);
    }

    private void setupToolbar() {
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupBadges() {
        FrameLayout badgeFrame = findViewById(R.id.badge_frame);
        BadgeDrawable badge = BadgeDrawable.create(this);
        badge.setNumber(99);
        badge.setBackgroundColor(getColor(R.color.seed)); // Use a theme color
        BadgeUtils.attachBadgeDrawable(badge, badgeFrame, null);
    }

    private void setupProgressIndicators() {
        LinearProgressIndicator linearProgress = findViewById(R.id.progress_linear_determinate);
        CircularProgressIndicator circularProgress = findViewById(R.id.progress_circular_determinate);

        findViewById(R.id.button_animate_progress).setOnClickListener(v -> {
            ObjectAnimator linearAnimator = ObjectAnimator.ofInt(linearProgress, "progress", 0, 100);
            linearAnimator.setDuration(2000);
            linearAnimator.setInterpolator(new LinearInterpolator());
            linearAnimator.start();

            ObjectAnimator circularAnimator = ObjectAnimator.ofInt(circularProgress, "progress", 0, 100);
            circularAnimator.setDuration(2000);
            circularAnimator.setInterpolator(new LinearInterpolator());
            circularAnimator.start();
        });
    }

    private void setupAnimatedCard() {
        handler = new Handler(Looper.getMainLooper());
        TextView priceText = findViewById(R.id.text_stock_price);
        TextView changeText = findViewById(R.id.text_stock_change);
        TextView volumeText = findViewById(R.id.text_stock_volume);
        Random random = new Random();
        DecimalFormat priceFormat = new DecimalFormat("$#,##0.00");
        DecimalFormat changeFormat = new DecimalFormat("+#,##0.00;-#,##0.00");
        DecimalFormat percentFormat = new DecimalFormat("(+#0.00%;-#0.00%)");

        animatedCardRunnable = new Runnable() {
            @Override
            public void run() {
                // Simulate stock price change
                double currentPrice = 145.67;
                double change = (random.nextDouble() * 2.0) - 1.0; // between -1.0 and 1.0
                double newPrice = currentPrice + change;
                double percentChange = (change / currentPrice);

                priceText.setText(priceFormat.format(newPrice));
                changeText.setText(String.format("%s %s", changeFormat.format(change), percentFormat.format(percentChange)));

                if(change < 0) {
                    changeText.setTextColor(Color.RED);
                } else {
                    changeText.setTextColor(Color.GREEN);
                }

                long volume = 1234567 + random.nextInt(10000) - 5000;
                volumeText.setText(String.format("Volume: %,d", volume));

                // Schedule the next update in 2-3 seconds
                handler.postDelayed(this, 2000 + random.nextInt(1000));
            }
        };
    }
}
