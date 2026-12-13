package me.callmetair.ontime;

import android.os.Bundle;

import android.view.View;
import android.widget.TextView;

/** Screen 4 - Main / Home. */
public class HomeActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        setupScreen(TAB_HOME);

        go(R.id.btn_qr, PaymentActivity.class);
        go(R.id.btn_settings, SettingsActivity.class);
        go(R.id.btn_notifications, NotificationsActivity.class);
        go(R.id.search_bar, PlanRouteActivity.class);
        go(R.id.btn_chat, ChatActivity.class);
        go(R.id.btn_taxi, RequestTaxiActivity.class);

        // Nearby stations
        go(R.id.station_central, StationDetailsActivity.class);
        go(R.id.station_city_hall, StationDetailsActivity.class);
        go(R.id.station_university, StationDetailsActivity.class);
        // Favorite places
        go(R.id.fav_home, PlanRouteActivity.class);
        go(R.id.fav_work, PlanRouteActivity.class);
        go(R.id.fav_school, PlanRouteActivity.class);

        // Toggle: Nearby Stations / Favorite Places
        View nearby = findViewById(R.id.list_nearby);
        View favorites = findViewById(R.id.list_favorites);
        TextView title = findViewById(R.id.txt_list_title);
        findViewById(R.id.seg_nearby).setOnClickListener(v -> {
            selectSegment(R.id.seg_nearby, R.drawable.bg_segment_on_orange, R.id.seg_nearby, R.id.seg_favorites);
            nearby.setVisibility(View.VISIBLE);
            favorites.setVisibility(View.GONE);
            title.setText("Nearby Bus Stations");
        });
        findViewById(R.id.seg_favorites).setOnClickListener(v -> {
            selectSegment(R.id.seg_favorites, R.drawable.bg_segment_on_orange, R.id.seg_nearby, R.id.seg_favorites);
            nearby.setVisibility(View.GONE);
            favorites.setVisibility(View.VISIBLE);
            title.setText("Favorite Places");
        });
    }
}
