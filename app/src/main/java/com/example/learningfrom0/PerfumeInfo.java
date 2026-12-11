package com.example.learningfrom0;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PerfumeInfo extends AppCompatActivity {

    private Perfume currentPerfume;
    private Button btnAddToCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_perfume_info);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.perfumeInfoLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. ربط العناصر من الـ XML
        ImageView imageDetail = findViewById(R.id.imagePerfumeDetail);
        TextView textName = findViewById(R.id.textPerfumeDetailName);
        TextView textBrand = findViewById(R.id.textPerfumeDetailBrand);
        TextView textPrice = findViewById(R.id.textPerfumeDetailPrice);
        TextView textRating = findViewById(R.id.textPerfumeDetailRating);
        TextView textDescription = findViewById(R.id.textPerfumeDetailDescription);
        btnAddToCart = findViewById(R.id.btnDetailAddToCart);
        Button btnBack = findViewById(R.id.btnDetailBack);

        // 2. استلام معلومات العطر والصورة القادمة من الـ Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("perfume_name");
        String brand = intent.getStringExtra("perfume_brand");
        double price = intent.getDoubleExtra("perfume_price", 0.0);
        double rating = intent.getDoubleExtra("perfume_rating", 0.0);
        String description = intent.getStringExtra("perfume_description");
        int imageResId = intent.getIntExtra("perfume_image", R.drawable.perfume_aura);

        // إنشاء كائن العطر الحالي
        currentPerfume = new Perfume(name, brand, price, description, rating, imageResId);

        // 3. عرض البيانات والصورة في العناصر على الشاشة
        textName.setText(name);
        textBrand.setText("الماركة: " + brand);
        textPrice.setText("$" + price);
        textRating.setText("⭐ " + rating);
        imageDetail.setImageResource(imageResId);

        if (description != null && !description.isEmpty()) {
            textDescription.setText(description);
        }

        // 4. تحديث حالة الزر (أضف للسلة أم إزالة من السلة)
        updateCartButtonState();

        // 5. عند الكبس على الزر (إضافة أو إزالة ديناميكية)
        btnAddToCart.setOnClickListener(v -> {
            if (CartManager.getInstance().isInCart(currentPerfume)) {
                // إزالة من السلة
                CartManager.getInstance().removeFromCart(currentPerfume);
                Toast.makeText(v.getContext(), "تمت إزالة " + currentPerfume.getName() + " من سلتك!", Toast.LENGTH_SHORT).show();
            } else {
                // إضافة للسلة
                CartManager.getInstance().addToCart(currentPerfume);
                Toast.makeText(v.getContext(), "تمت إضافة " + currentPerfume.getName() + " إلى سلتك! 🛒", Toast.LENGTH_SHORT).show();
            }
            // تحديث نص الزر فوراً بعد الكبس
            updateCartButtonState();
        });

        // 6. تفعيل زر "الرجوع"
        btnBack.setOnClickListener(v -> finish());
    }

    // دالة لتحديث شكل ونص الزر بناءً على هل العطر في السلة أم لا
    private void updateCartButtonState() {
        if (CartManager.getInstance().isInCart(currentPerfume)) {
            btnAddToCart.setText("إزالة من السلة 🗑️");
        } else {
            btnAddToCart.setText("أضف للسلة 🛒");
        }
    }
}
