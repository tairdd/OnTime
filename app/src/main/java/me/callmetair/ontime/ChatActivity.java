package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 14 - Chat with OnTime AI. */
public class ChatActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        setupScreen(TAB_CHAT);

        go(R.id.btn_show_route, RouteDetailsActivity.class);
        toast(R.id.btn_send, "AI chat will be connected later");
        toast(R.id.sugg_1, "AI chat will be connected later");
        toast(R.id.sugg_2, "AI chat will be connected later");
        toast(R.id.sugg_3, "AI chat will be connected later");
    }
}
