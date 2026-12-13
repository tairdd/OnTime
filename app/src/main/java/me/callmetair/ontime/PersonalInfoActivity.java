package me.callmetair.ontime;

import android.os.Bundle;

/** Extra screen - Personal Information (opened from Profile). */
public class PersonalInfoActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);
        setupScreen(TAB_NONE);

        findViewById(R.id.btn_save).setOnClickListener(v -> finish());
    }
}
