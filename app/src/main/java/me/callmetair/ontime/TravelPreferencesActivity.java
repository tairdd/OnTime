package me.callmetair.ontime;

import android.os.Bundle;

/** Extra screen - Travel Preferences (opened from Profile). */
public class TravelPreferencesActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_travel_preferences);
        setupScreen(TAB_NONE);

        findViewById(R.id.btn_save).setOnClickListener(v -> finish());
    }
}
