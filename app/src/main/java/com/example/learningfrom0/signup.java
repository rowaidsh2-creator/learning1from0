package com.example.learningfrom0;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class signup extends Fragment {

    private EditText etUsername, etPassword;
    private Button btnSignup, btnBackSignup;
    private TextView tvLoginLink;

    public signup() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_signup, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ربط العناصر
        etUsername = view.findViewById(R.id.etUsernameSignup);
        etPassword = view.findViewById(R.id.etPasswordSignup);
        btnSignup = view.findViewById(R.id.btnSignupSignup);
        btnBackSignup = view.findViewById(R.id.btnBackSignup);
        tvLoginLink = view.findViewById(R.id.tvLoginLinkSignup);

        // زر ورابط الرجوع لتسجيل الدخول
        View.OnClickListener backToLoginListener = v -> gotoLoginFragment();
        tvLoginLink.setOnClickListener(backToLoginListener);
        if (btnBackSignup != null) {
            btnBackSignup.setOnClickListener(backToLoginListener);
        }

        // زر إنشاء حساب جديد
        btnSignup.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(getActivity(), "يرجى تعبئة جميع الحقول!", Toast.LENGTH_SHORT).show();
                return;
            }

            // إجراء إنشاء حساب بـ Firebase Auth
            FireBaseServices.getInstance().getAuth().createUserWithEmailAndPassword(username, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(getActivity(), "تم إنشاء الحساب بنجاح! ✨", Toast.LENGTH_SHORT).show();

                            // الانتقال فوراً لشاشة الترحيب WelcomeActivity
                            Intent intent = new Intent(getActivity(), WelcomeActivity.class);
                            startActivity(intent);
                            if (getActivity() != null) {
                                getActivity().finish();
                            }
                        } else {
                            Toast.makeText(getActivity(), "فشل إنشاء الحساب! كلمة السر يجب أن تكون 6 خانات أو أكثر.", Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }

    private void gotoLoginFragment() {
        if (getActivity() != null) {
            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.fragmentContainerAuth, new login());
            ft.commit();
        }
    }
}
