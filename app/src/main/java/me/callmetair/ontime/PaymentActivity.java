package me.callmetair.ontime;

import android.os.Bundle;

/** Screen 13 - Payment / Barcode. */
public class PaymentActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);
        setupScreen(TAB_HOME);

        toast(R.id.btn_add_credit, "Add credit - coming soon");
        toast(R.id.btn_add_method, "Add payment method - coming soon");
        toast(R.id.row_card, "Rav-Kav card details - coming soon");
    }
}
