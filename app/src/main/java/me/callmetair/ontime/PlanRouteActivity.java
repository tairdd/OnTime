package me.callmetair.ontime;

import android.os.Bundle;

import android.view.View;
import android.widget.ImageView;

/** Screen 5 - Plan Your Route. */
public class PlanRouteActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plan_route);
        setupScreen(TAB_SEARCH);

        go(R.id.seg_lines, LineDetailsActivity.class);
        go(R.id.seg_stations, BusStationsActivity.class);
        setupSegments(R.drawable.bg_segment_on_purple, R.id.seg_now, R.id.seg_depart, R.id.seg_arrive);
        go(R.id.btn_search, RouteResultsActivity.class);

        // Expand / collapse the preferences list
        View list = findViewById(R.id.list_preferences);
        ImageView arrow = findViewById(R.id.img_pref_arrow);
        findViewById(R.id.btn_preferences).setOnClickListener(v -> {
            boolean open = list.getVisibility() == View.VISIBLE;
            list.setVisibility(open ? View.GONE : View.VISIBLE);
            arrow.setImageResource(open ? R.drawable.ic_expand : R.drawable.ic_collapse);
        });
    }
}
