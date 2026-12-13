package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 21 - Map. */
public class MapActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);
        setupScreen(TAB_MAP);

        go(R.id.row_route, RouteDetailsActivity.class);
        go(R.id.btn_start, RouteJourneyActivity.class);
        go(R.id.btn_plan_from_here, PlanRouteActivity.class);
        toast(R.id.btn_zoom_in, "Map will be connected later");
        toast(R.id.btn_zoom_out, "Map will be connected later");
        toast(R.id.btn_my_location, "Map will be connected later");
    }
}
