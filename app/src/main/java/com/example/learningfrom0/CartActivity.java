package com.example.learningfrom0;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private TextView textEmptyCart;
    private RecyclerView recyclerViewCart;
    private Button btnCheckoutCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.cartLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. ربط العناصر
        textEmptyCart = findViewById(R.id.textEmptyCart);
        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        btnCheckoutCart = findViewById(R.id.btnCheckoutCart);

        // 2. زر العودة
        Button btnBackFromCart = findViewById(R.id.btnBackFromCart);
        btnBackFromCart.setOnClickListener(v -> finish());

        // 3. زر الدفع (Checkout)
        btnCheckoutCart.setOnClickListener(v -> {
            List<Perfume> cartList = CartManager.getInstance().getCartList();
            if (cartList.isEmpty()) {
                Toast.makeText(this, "سلتك فارغة حالياً! أضف بعض العطور أولاً.", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // تحديث القائمة في كل مرة تفتح فيها شاشة السلة
        refreshCartUI();
    }

    private void refreshCartUI() {
        List<Perfume> cartList = CartManager.getInstance().getCartList();

        if (cartList.isEmpty()) {
            // إذا كانت السلة فارغة
            textEmptyCart.setVisibility(View.VISIBLE);
            recyclerViewCart.setVisibility(View.GONE);
        } else {
            // إذا كان فيها عطور
            textEmptyCart.setVisibility(View.GONE);
            recyclerViewCart.setVisibility(View.VISIBLE);

            recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
            PerfumeAdapter adapter = new PerfumeAdapter(cartList);
            recyclerViewCart.setAdapter(adapter);
        }
    }
}
