package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 2 - Login. */
public class LoginActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        setupScreen(TAB_NONE);

        goAndClear(R.id.btn_login, HomeActivity.class);
        go(R.id.btn_create_account, CreateAccountActivity.class);
        goAndClear(R.id.btn_guest, HomeActivity.class);
        toast(R.id.btn_forgot, "Password reset - coming soon");
        toast(R.id.btn_lang_he, "Hebrew - coming soon");
    }
}
