package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 19 - Line Details. */
public class LineDetailsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_line_details);
        setupScreen(TAB_SEARCH);

        setupSegments(R.drawable.bg_segment_on_purple, R.id.seg_stops, R.id.seg_schedule, R.id.seg_info);
        go(R.id.stop_1, StationDetailsActivity.class);
        go(R.id.stop_2, StationDetailsActivity.class);
        go(R.id.stop_3, StationDetailsActivity.class);
        go(R.id.stop_4, StationDetailsActivity.class);
        go(R.id.stop_5, StationDetailsActivity.class);
        go(R.id.btn_view_map, MapActivity.class);
        toast(R.id.btn_save_line, "Line saved to favorites");
        toast(R.id.btn_favorite, "Line saved to favorites");
    }
}
