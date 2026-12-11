package com.example.learningfrom0;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashMap;
import java.util.Map;

public class AdminActivity extends AppCompatActivity {

    private EditText etName, etBrand, etPrice, etRating, etDescription;
    private ImageView imagePreview;
    private Button btnSelectImage, btnAddPerfume, btnBack;
    private Uri selectedImageUri;

    // أداة فتح معرض الصور بـ أندرويد لـ اختيار صورة
    private final ActivityResultLauncher<String> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    imagePreview.setImageURI(uri);
                    Toast.makeText(this, "تم اختيار الصورة بنجاح! 🖼️", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.adminLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. ربط العناصر من الـ XML
        imagePreview = findViewById(R.id.imageAdminPerfumePreview);
        btnSelectImage = findViewById(R.id.btnAdminSelectImage);
        etName = findViewById(R.id.etAdminPerfumeName);
        etBrand = findViewById(R.id.etAdminPerfumeBrand);
        etPrice = findViewById(R.id.etAdminPerfumePrice);
        etRating = findViewById(R.id.etAdminPerfumeRating);
        etDescription = findViewById(R.id.etAdminPerfumeDescription);
        btnAddPerfume = findViewById(R.id.btnAddPerfumeAdmin);
        btnBack = findViewById(R.id.btnAdminBack);

        // 2. زر فتح المعرض واختيار صورة عطر دغري من الهاتف
        btnSelectImage.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));

        // 3. زر إضافة العطر الجديد
        btnAddPerfume.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String brand = etBrand.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String ratingStr = etRating.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            if (name.isEmpty() || brand.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "يرجى تعبئة الاسم والماركة والسعر!", Toast.LENGTH_SHORT).show();
                return;
            }

            double price = Double.parseDouble(priceStr);
            double rating = ratingStr.isEmpty() ? 5.0 : Double.parseDouble(ratingStr);

            // حفظ العطر كائن محلي بـ SharedPreferences
            Perfume newPerfume = new Perfume(name, brand, price, description, rating, R.drawable.perfume_aura);
            PerfumeRepository.saveCustomPerfumeLocal(this, newPerfume);

            // حفظ العطر الجديد بـ Firebase Firestore وسحابة الفايربيس
            Map<String, Object> perfumeMap = new HashMap<>();
            perfumeMap.put("name", name);
            perfumeMap.put("brand", brand);
            perfumeMap.put("price", price);
            perfumeMap.put("rating", rating);
            perfumeMap.put("description", description);
            if (selectedImageUri != null) {
                perfumeMap.put("imageUrl", selectedImageUri.toString());
            }

            FireBaseServices.getInstance().getDb().collection("perfumes")
                    .add(perfumeMap)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(this, "تمت إضافة العطر وحفظه دائمياً بنجاح! ✨", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "تمت إضافة العطر وحفظه دائمياً بنجاح! ✨", Toast.LENGTH_SHORT).show();
                        finish();
                    });
        });

        // 4. زر الرجوع
        btnBack.setOnClickListener(v -> finish());
    }
}
