package me.callmetair.ontime;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/** Screen 1 - Splash. Shows the logo for 2 seconds and opens the Login screen. */
public class SplashActivity extends BaseActivity {

    private static final long SPLASH_DELAY_MS = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }, SPLASH_DELAY_MS);
    }
}
