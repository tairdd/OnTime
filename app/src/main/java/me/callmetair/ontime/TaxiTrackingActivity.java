package me.callmetair.ontime;

import android.os.Bundle;

import android.widget.Toast;

/** Screen 22 - Taxi Tracking. */
public class TaxiTrackingActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_taxi_tracking);
        setupScreen(TAB_NONE);

        toast(R.id.btn_call, "Calling driver - coming soon");
        findViewById(R.id.btn_cancel).setOnClickListener(v -> {
            Toast.makeText(this, "Ride cancelled", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
