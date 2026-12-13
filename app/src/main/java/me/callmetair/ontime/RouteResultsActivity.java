package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 6 - Route Results. */
public class RouteResultsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_results);
        setupScreen(TAB_SEARCH);

        go(R.id.route_1, RouteDetailsActivity.class);
        go(R.id.route_2, RouteDetailsActivity.class);
        go(R.id.route_3, RouteDetailsActivity.class);
        go(R.id.route_4, RouteDetailsActivity.class);
    }
}
