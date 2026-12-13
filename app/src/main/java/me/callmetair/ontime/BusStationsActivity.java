package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 8 - Bus Stations. */
public class BusStationsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bus_stations);
        setupScreen(TAB_SEARCH);

        setupSegments(R.drawable.bg_segment_on_orange, R.id.seg_favorites, R.id.seg_recent, R.id.seg_nearby);
        go(R.id.station_central, StationDetailsActivity.class);
        go(R.id.station_city_hall, StationDetailsActivity.class);
        go(R.id.station_university, StationDetailsActivity.class);
        go(R.id.station_mall, StationDetailsActivity.class);
        go(R.id.station_west_end, StationDetailsActivity.class);
    }
}
