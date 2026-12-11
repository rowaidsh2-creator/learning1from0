package com.example.learningfrom0;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;

public class AuthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // فحص تلقائي: إذا كان المستخدم مسجلاً دخوله بالفعل من قبل، ينقله فوراً لشاشة الترحيب بالموقع
       /* if (FireBaseServices.getInstance().getAuth().getCurrentUser() != null) {
            Intent intent = new Intent(AuthActivity.this, WelcomeActivity.class);
            startActivity(intent);
            finish();
            return;
        }*/

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_auth);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.fragmentContainerAuth), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // تحميل شاشة تسجيل الدخول الافتراضية
        if (savedInstanceState == null) {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.fragmentContainerAuth, new login());
            ft.commit();
        }
    }
}
