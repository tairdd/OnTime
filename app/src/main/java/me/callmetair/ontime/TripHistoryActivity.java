package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 11 - Trip History. */
public class TripHistoryActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_history);
        setupScreen(TAB_PROFILE);

        go(R.id.trip_1, RouteDetailsActivity.class);
        go(R.id.trip_2, RouteDetailsActivity.class);
        go(R.id.trip_3, RouteDetailsActivity.class);
        go(R.id.trip_4, RouteDetailsActivity.class);
        go(R.id.trip_5, RouteDetailsActivity.class);
        go(R.id.btn_plan_similar, PlanRouteActivity.class);
    }
}
