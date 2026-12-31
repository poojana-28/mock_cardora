package com.cardora.app.ui.splash;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.cardora.app.databinding.ActivitySplashBinding;
import com.cardora.app.ui.main.MainActivity;

/**
 * Branded launch screen displaying Cardora's emblem, app name, and tagline
 * before transitioning smoothly to {@link MainActivity}.
 */
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY_MS = 1000L;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable launchMain = () -> {
        if (!isFinishing()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        ActivitySplashBinding binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Subtle entrance animation for logo and wordmark
        binding.splashBrandContainer.setAlpha(0f);
        binding.splashBrandContainer.setScaleX(0.92f);
        binding.splashBrandContainer.setScaleY(0.92f);
        binding.splashBrandContainer.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(420L)
                .start();

        handler.postDelayed(launchMain, SPLASH_DELAY_MS);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(launchMain);
    }
}
