package me.callmetair.ontime;

import android.os.Bundle;

import android.widget.Toast;

/** Screen 18 - Report an Issue. */
public class ReportIssueActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_issue);
        setupScreen(TAB_NONE);

        findViewById(R.id.btn_submit).setOnClickListener(v -> {
            Toast.makeText(this, "Report sent. Thank you!", Toast.LENGTH_SHORT).show();
            finish();
        });
        toast(R.id.btn_add_photo, "Add photo - coming soon");
    }
}
