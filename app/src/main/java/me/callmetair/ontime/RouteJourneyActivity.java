package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 7 - Route Journey (active trip). */
public class RouteJourneyActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_journey);
        setupScreen(TAB_NONE);

        go(R.id.btn_alternative, RouteResultsActivity.class);
        goAndClear(R.id.btn_end_route, HomeActivity.class);
    }
}
