package com.example.learningfrom0;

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

public class forgotmypassword extends Fragment {

    private EditText etEmail;
    private Button btnReset, btnBackForgot;
    private TextView tvLoginLink;

    public forgotmypassword() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_forgotmypassword, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ربط العناصر
        etEmail = view.findViewById(R.id.etEmailForgot);
        btnReset = view.findViewById(R.id.btnResetForgot);
        btnBackForgot = view.findViewById(R.id.btnBackForgot);
        tvLoginLink = view.findViewById(R.id.tvLoginLinkForgot);

        // زر ورابط الرجوع لتسجيل الدخول
        View.OnClickListener backToLoginListener = v -> gotoLoginFragment();
        tvLoginLink.setOnClickListener(backToLoginListener);
        if (btnBackForgot != null) {
            btnBackForgot.setOnClickListener(backToLoginListener);
        }

        // زر إرسال رابط الضبط
        btnReset.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(getActivity(), "يرجى كتابة البريد الإلكتروني!", Toast.LENGTH_SHORT).show();
                return;
            }

            // إرسال رسالة الضبط بـ Firebase Auth
            FireBaseServices.getInstance().getAuth().sendPasswordResetEmail(email)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(getActivity(), "افحص بريدك الإلكتروني لضبط كلمة السر! 🔐", Toast.LENGTH_SHORT).show();
                            gotoLoginFragment();
                        } else {
                            Toast.makeText(getActivity(), "فشل الإرسال! تأكد من صحة البريد المدخل.", Toast.LENGTH_SHORT).show();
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
