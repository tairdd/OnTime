package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 16 - Profile. */
public class ProfileActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        setupScreen(TAB_PROFILE);

        go(R.id.btn_settings, SettingsActivity.class);
        go(R.id.row_user, PersonalInfoActivity.class);
        go(R.id.menu_personal, PersonalInfoActivity.class);
        go(R.id.menu_preferences, TravelPreferencesActivity.class);
        go(R.id.menu_places, FavoritesActivity.class);
        go(R.id.menu_history, TripHistoryActivity.class);
        go(R.id.menu_favorites, FavoritesActivity.class);
        go(R.id.menu_payment, PaymentActivity.class);
        goAndClear(R.id.menu_logout, LoginActivity.class);
    }
}
