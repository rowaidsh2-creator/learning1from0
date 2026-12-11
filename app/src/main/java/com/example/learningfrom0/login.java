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

public class login extends Fragment {

    private EditText etUsername, etPassword;
    private TextView tvSignupLink, tvForgotLink;
    private Button btnlogin;

    public login() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ربط العناصر
        etUsername = view.findViewById(R.id.etUsernamelogin);
        etPassword = view.findViewById(R.id.etPasswordlogin);
        btnlogin = view.findViewById(R.id.btnloginlogin);
        tvSignupLink = view.findViewById(R.id.tvSignupLinkLogin);
        tvForgotLink = view.findViewById(R.id.tvForgotLinkLogin);

        // رابط الانتقال لشاشة إنشاء حساب جديد
        tvSignupLink.setOnClickListener(v -> gotoSignupFragment());

        // رابط الانتقال لشاشة نسيت كلمة السر
        tvForgotLink.setOnClickListener(v -> gotoForgotFragment());

        // زر دخول (Enter)
        btnlogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(getActivity(), "يرجى تعبئة جميع الحقول!", Toast.LENGTH_SHORT).show();
                return;
            }

            // إجراء تسجيل الدخول بـ Firebase Auth
            FireBaseServices.getInstance().getAuth().signInWithEmailAndPassword(username, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(getActivity(), "تم تسجيل الدخول بنجاح! 🔑", Toast.LENGTH_SHORT).show();

                            // الانتقال فوراً لشاشة الترحيب WelcomeActivity
                            Intent intent = new Intent(getActivity(), WelcomeActivity.class);
                            startActivity(intent);
                            if (getActivity() != null) {
                                getActivity().finish();
                            }
                        } else {
                            Toast.makeText(getActivity(), "فشل تسجيل الدخول! تأكد من البريد وكلمة السر.", Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }

    private void gotoSignupFragment() {
        if (getActivity() != null) {
            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.fragmentContainerAuth, new signup());
            ft.commit();
        }
    }

    private void gotoForgotFragment() {
        if (getActivity() != null) {
            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.fragmentContainerAuth, new forgotmypassword());
            ft.commit();
        }
    }
}
