package me.callmetair.ontime;

import android.os.Bundle;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/** Screen 12 - Request a Taxi. */
public class RequestTaxiActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_taxi);
        setupScreen(TAB_HOME);

        go(R.id.btn_request_taxi, TaxiTrackingActivity.class);
        int[] options = {R.id.opt_standard, R.id.opt_premium, R.id.opt_van};
        for (int id : options) {
            findViewById(id).setOnClickListener(v -> selectOption(v.getId(), options));
        }
    }

    /** Highlights the selected taxi type (UI only). */
    private void selectOption(int selectedId, int[] options) {
        int[] icons = {R.id.opt_standard_icon, R.id.opt_premium_icon, R.id.opt_van_icon};
        int[] labels = {R.id.opt_standard_label, R.id.opt_premium_label, R.id.opt_van_label};
        for (int i = 0; i < options.length; i++) {
            boolean selected = options[i] == selectedId;
            View option = findViewById(options[i]);
            if (selected) {
                option.setBackgroundResource(R.drawable.bg_segment_on_orange);
            } else {
                option.setBackground(null);
            }
            ((ImageView) findViewById(icons[i])).setColorFilter(getColor(selected ? R.color.white : R.color.purple));
            ((TextView) findViewById(labels[i])).setTextColor(getColor(selected ? R.color.white : R.color.text_gray));
        }
    }
}
