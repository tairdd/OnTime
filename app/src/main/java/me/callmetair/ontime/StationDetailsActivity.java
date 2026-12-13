package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 9 - Station Details. */
public class StationDetailsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_station_details);
        setupScreen(TAB_SEARCH);

        go(R.id.line_12, LineDetailsActivity.class);
        go(R.id.line_18, LineDetailsActivity.class);
        go(R.id.line_22, LineDetailsActivity.class);
        go(R.id.line_26, LineDetailsActivity.class);
        go(R.id.btn_view_map, MapActivity.class);
        toast(R.id.btn_save_favorite, "Saved to favorites");
        toast(R.id.btn_favorite, "Saved to favorites");
    }
}
