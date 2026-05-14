package com.hastashilpa.artisan;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        View icon = findViewById(R.id.splashIcon);
        icon.setAlpha(0f);
        icon.setScaleX(0.75f);
        icon.setScaleY(0.75f);

        AnimatorSet set = new AnimatorSet();
        set.playTogether(
                ObjectAnimator.ofFloat(icon, View.ALPHA, 0f, 1f),
                ObjectAnimator.ofFloat(icon, View.SCALE_X, 0.75f, 1.08f, 1f),
                ObjectAnimator.ofFloat(icon, View.SCALE_Y, 0.75f, 1.08f, 1f)
        );
        set.setDuration(1100);
        set.start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }, 2500);
    }
}
