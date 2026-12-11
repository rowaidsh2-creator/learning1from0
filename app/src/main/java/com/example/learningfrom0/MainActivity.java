package com.example.learningfrom0;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Perfume> perfumeList;
    private PerfumeAdapter adapter;
    private FloatingActionButton fabAddPerfumeAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. إنشاء قائمة عطور حقيقية ومتنوعة مع الصور الفخمة!
        perfumeList = new ArrayList<>();
        perfumeList.add(new Perfume("valentino", "Born in Roma", 85.50, "An enchanting blend of amber and floral.", 4.9, R.drawable.valentino_born_in_roma));
        perfumeList.add(new Perfume("Sauvage", "Dior", 120.00, "Radically fresh composition, raw and noble.", 4.8, R.drawable.dior_sauvage));
        perfumeList.add(new Perfume("Bleu de Chanel", "Chanel", 145.00, "A woody aromatic fragrance for men.", 4.9, R.drawable.bleu_de_chanel));
        perfumeList.add(new Perfume("Black Opium", "Yves Saint Laurent", 115.00, "Seductively intoxicating warm scent.", 4.7, R.drawable.black_opium));
        perfumeList.add(new Perfume("Aventus", "Creed", 325.00, "Sensual, audacious and contemporary scent.", 5.0, R.drawable.creed_aventus));
        perfumeList.add(new Perfume("Baccarat Rouge 540", "Maison Francis Kurkdjian", 350.00, "Luminous and intense amber floral.", 4.9, R.drawable.baccarat_rouge));

        // 2. ربط الـ RecyclerView الموجود في الـ XML
        RecyclerView recyclerView = findViewById(R.id.recyclerViewPerfumes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new PerfumeAdapter(perfumeList);
        recyclerView.setAdapter(adapter);

        // 3. زر الأدمن (+) لإضافة عطور جديدة
        fabAddPerfumeAdmin = findViewById(R.id.fabAddPerfumeAdmin);
        fabAddPerfumeAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdminActivity.class);
            startActivity(intent);
        });

        // 4. ربط زر الرجوع للرئيسية
        Button btnReturnToHome = findViewById(R.id.btnReturnToHome);
        btnReturnToHome.setOnClickListener(v -> finish());

        // 5. ربط زر "سلة المشتريات 🛒" للانتقال لشاشة السلة
        Button btnGoToCart = findViewById(R.id.btnGoToCart);
        btnGoToCart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        checkAdminRights();
        loadLocalCustomPerfumes();
        loadFirebasePerfumes();
    }

    // فحص هل المستخدم الحالي هو الأدمن صاحب الإيميل rowaidsh2@gmail.com حصراً؟
    private void checkAdminRights() {
        FirebaseUser currentUser = FireBaseServices.getInstance().getAuth().getCurrentUser();
        if (currentUser != null && currentUser.getEmail() != null &&
                currentUser.getEmail().trim().equalsIgnoreCase("rowaidsh2@gmail.com")) {
            // إظهار زر الأدمن (+) حصراً للأنيميشن لهذا الإيميل
            fabAddPerfumeAdmin.setVisibility(View.VISIBLE);
        } else {
            // إخفاء زر الأدمن (+) لجميع المستخدمين الآخرين!
            fabAddPerfumeAdmin.setVisibility(View.GONE);
        }
    }

    // جلب العطور المحفوظة محلياً على ذاكرة الهاتف
    private void loadLocalCustomPerfumes() {
        List<Perfume> localPerfumes = PerfumeRepository.getLocalPerfumes(this);
        for (Perfume p : localPerfumes) {
            if (!containsPerfumeName(p.getName())) {
                perfumeList.add(0, p);
            }
        }
        adapter.notifyDataSetChanged();
    }

    // جلب العطور المضافة جديداً من الفايربيس Firestore وعرضها في القائمة
    private void loadFirebasePerfumes() {
        FireBaseServices.getInstance().getDb().collection("perfumes")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    for (DocumentSnapshot doc : queryDocumentSnapshots) {
                        String name = doc.getString("name");
                        String brand = doc.getString("brand");
                        Double price = doc.getDouble("price");
                        Double rating = doc.getDouble("rating");
                        String description = doc.getString("description");

                        if (name != null && !containsPerfumeName(name)) {
                            Perfume newPerfume = new Perfume(
                                    name,
                                    brand != null ? brand : "Aura Exclusive",
                                    price != null ? price : 100.0,
                                    description != null ? description : "عطر جديد مضاف من الأدمن 🌸",
                                    rating != null ? rating : 5.0,
                                    R.drawable.perfume_aura
                            );
                            perfumeList.add(0, newPerfume);
                        }
                    }
                    adapter.notifyDataSetChanged();
                });
    }

    private boolean containsPerfumeName(String name) {
        for (Perfume p : perfumeList) {
            if (p.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
}
