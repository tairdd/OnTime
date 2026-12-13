package me.callmetair.ontime;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Base class for all OnTime screens.
 * Contains only UI helpers for moving between screens (no business logic yet).
 */
public abstract class BaseActivity extends Activity {

    // Bottom navigation tabs
    protected static final int TAB_NONE = -1;
    protected static final int TAB_HOME = 0;
    protected static final int TAB_SEARCH = 1;
    protected static final int TAB_MAP = 2;
    protected static final int TAB_CHAT = 3;
    protected static final int TAB_PROFILE = 4;

    private static final int[] NAV_ITEMS = {R.id.nav_home, R.id.nav_search, R.id.nav_map, R.id.nav_chat, R.id.nav_profile};
    private static final int[] NAV_ICONS = {R.id.nav_home_icon, R.id.nav_search_icon, R.id.nav_map_icon, R.id.nav_chat_icon, R.id.nav_profile_icon};
    private static final int[] NAV_LABELS = {R.id.nav_home_label, R.id.nav_search_label, R.id.nav_map_label, R.id.nav_chat_label, R.id.nav_profile_label};
    private static final Class<?>[] NAV_TARGETS = {HomeActivity.class, PlanRouteActivity.class, MapActivity.class, ChatActivity.class, ProfileActivity.class};

    /** Call after setContentView(): wires the back button and the bottom navigation (if the layout has them). */
    protected void setupScreen(int selectedTab) {
        View back = findViewById(R.id.btn_back);
        if (back != null) {
            back.setOnClickListener(v -> finish());
        }
        if (findViewById(R.id.bottom_nav) != null) {
            setupBottomNav(selectedTab);
        }
        clipRoundedImages(getWindow().getDecorView());
    }

    private void setupBottomNav(int selectedTab) {
        int purple = getColor(R.color.purple);
        int gray = getColor(R.color.text_gray);
        for (int i = 0; i < NAV_ITEMS.length; i++) {
            boolean selected = i == selectedTab;
            ImageView icon = findViewById(NAV_ICONS[i]);
            TextView label = findViewById(NAV_LABELS[i]);
            icon.setColorFilter(selected ? purple : gray);
            label.setTextColor(selected ? purple : gray);

            final int tab = i;
            findViewById(NAV_ITEMS[i]).setOnClickListener(v -> {
                if (tab == selectedTab) return;
                Intent intent = new Intent(this, NAV_TARGETS[tab]);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                overridePendingTransition(0, 0);
            });
        }
    }

    /** Opens another screen when the view with the given id is clicked. */
    protected void go(int viewId, Class<?> target) {
        View view = findViewById(viewId);
        if (view != null) {
            view.setOnClickListener(v -> startActivity(new Intent(this, target)));
        }
    }

    /** Opens a screen and clears the back stack (used after login / logout). */
    protected void goAndClear(int viewId, Class<?> target) {
        View view = findViewById(viewId);
        if (view != null) {
            view.setOnClickListener(v -> {
                Intent intent = new Intent(this, target);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            });
        }
    }

    /** Shows a short message for buttons that do not have a screen yet. */
    protected void toast(int viewId, String message) {
        View view = findViewById(viewId);
        if (view != null) {
            view.setOnClickListener(v -> Toast.makeText(this, message, Toast.LENGTH_SHORT).show());
        }
    }

    /**
     * Makes a group of TextViews behave like a segmented control (tabs).
     * Only changes the look of the selected item.
     */
    protected void setupSegments(int selectedBackground, int... ids) {
        for (int id : ids) {
            findViewById(id).setOnClickListener(v -> selectSegment(v.getId(), selectedBackground, ids));
        }
    }

    protected void selectSegment(int selectedId, int selectedBackground, int... ids) {
        for (int id : ids) {
            TextView t = findViewById(id);
            boolean selected = id == selectedId;
            if (selected) {
                t.setBackgroundResource(selectedBackground);
            } else {
                t.setBackground(null);
            }
            t.setTextColor(getColor(selected ? R.color.white : R.color.text_gray));
        }
    }

    /** Images marked with android:tag="clip" get rounded corners from their background shape. */
    private void clipRoundedImages(View view) {
        if ("clip".equals(view.getTag())) {
            view.setClipToOutline(true);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                clipRoundedImages(group.getChildAt(i));
            }
        }
    }
}
