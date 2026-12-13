package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 20 - Route Details. */
public class RouteDetailsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_details);
        setupScreen(TAB_NONE);

        go(R.id.btn_start_navigation, RouteJourneyActivity.class);
        toast(R.id.btn_favorite, "Route saved to favorites");
    }
}
