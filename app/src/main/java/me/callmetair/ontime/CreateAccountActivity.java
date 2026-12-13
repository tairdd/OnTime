package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 3 - Create Account. */
public class CreateAccountActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);
        setupScreen(TAB_NONE);

        goAndClear(R.id.btn_create_account, HomeActivity.class);
        findViewById(R.id.btn_go_login).setOnClickListener(v -> finish());
    }
}
