package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 10 - Favorites. */
public class FavoritesActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
        setupScreen(TAB_PROFILE);

        setupSegments(R.drawable.bg_segment_on_orange, R.id.seg_places, R.id.seg_routes, R.id.seg_stations);
        go(R.id.fav_home, PlanRouteActivity.class);
        go(R.id.fav_work, PlanRouteActivity.class);
        go(R.id.fav_school, PlanRouteActivity.class);
        go(R.id.fav_route_1, RouteDetailsActivity.class);
        go(R.id.fav_route_2, RouteDetailsActivity.class);
        go(R.id.fav_station_1, StationDetailsActivity.class);
        go(R.id.fav_station_2, StationDetailsActivity.class);
        toast(R.id.btn_edit, "Edit favorites - coming soon");
    }
}
