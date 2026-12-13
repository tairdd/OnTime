package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 17 - Settings. */
public class SettingsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        setupScreen(TAB_PROFILE);

        toast(R.id.row_map_settings, "Map settings - coming soon");
        toast(R.id.row_language, "Language selection - coming soon");
        toast(R.id.row_terms, "Terms of use - coming soon");
        toast(R.id.row_privacy, "Privacy policy - coming soon");
        toast(R.id.row_about, "OnTime - Plan. Ride. Arrive.");
        go(R.id.row_complaint, ReportIssueActivity.class);
    }
}
