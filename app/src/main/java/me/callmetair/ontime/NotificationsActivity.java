package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 15 - Notifications. */
public class NotificationsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);
        setupScreen(TAB_NONE);

        setupSegments(R.drawable.bg_segment_on_orange, R.id.seg_all, R.id.seg_alerts, R.id.seg_system);
        go(R.id.notif_1, LineDetailsActivity.class);
        go(R.id.notif_2, RouteDetailsActivity.class);
        go(R.id.notif_3, LineDetailsActivity.class);
        go(R.id.notif_4, RouteJourneyActivity.class);
        go(R.id.notif_5, LineDetailsActivity.class);
    }
}
