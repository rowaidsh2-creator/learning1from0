package com.example.learningfrom0;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class CheckoutActivity extends AppCompatActivity {

    private TextView textItemCount, textTotal;
    private RadioGroup rgPaymentMethods;
    private Button btnConfirm, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_checkout);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.checkoutLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. ربط العناصر من الـ XML
        textItemCount = findViewById(R.id.textCheckoutItemCount);
        textTotal = findViewById(R.id.textCheckoutTotal);
        rgPaymentMethods = findViewById(R.id.rgPaymentMethods);
        btnConfirm = findViewById(R.id.btnConfirmCheckout);
        btnBack = findViewById(R.id.btnBackFromCheckout);

        // 2. حساب إجمالي المبلغ وعدد عطور السلة
        calculateOrderTotal();

        // 3. تأكيد الدفع والتوصيل
        btnConfirm.setOnClickListener(v -> {
            int selectedRadioId = rgPaymentMethods.getCheckedRadioButtonId();
            RadioButton selectedRadio = findViewById(selectedRadioId);
            String paymentMethod = selectedRadio != null ? selectedRadio.getText().toString() : "كاش";

            Toast.makeText(this, "تمت عملية الشراء بنجاح عبر " + paymentMethod + "! 🎉\nشكراً لشرائك من متجر Aura!", Toast.LENGTH_LONG).show();

            // تفريغ سلة المشتريات بعد الشراء بنجاح
            CartManager.getInstance().getCartList().clear();
            finish();
        });

        // 4. زر الرجوع
        btnBack.setOnClickListener(v -> finish());
    }

    private void calculateOrderTotal() {
        List<Perfume> cartList = CartManager.getInstance().getCartList();
        double totalSum = 0;
        int totalItemsCount = 0;

        for (Perfume perfume : cartList) {
            totalSum += (perfume.getPrice() * perfume.getQuantity());
            totalItemsCount += perfume.getQuantity();
        }

        textItemCount.setText("عدد عطور السلة الإجمالي: " + totalItemsCount);
        textTotal.setText("إجمالي المبلغ: $" + String.format("%.2f", totalSum));
    }
}
