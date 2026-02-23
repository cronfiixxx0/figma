package com.example.figma;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class registr extends AppCompatActivity {
    private FirebaseAuth firebaseAuth;

    private EditText mail, pass;
    private Button  log;
    private TextView sipn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registr);


        firebaseAuth = FirebaseAuth.getInstance();

        // Находим View по ID (важно: после setContentView!)
        mail = findViewById(R.id.editTextTextEmailAddress);
        pass = findViewById(R.id.editTextNumberPassword);
        log = findViewById(R.id.button2);

        sipn = findViewById(R.id.textView3);
        sipn.setOnClickListener(v1 -> {
            Intent intent1 = new Intent(registr.this, Logiin.class);
            startActivity(intent1);
        });

        log.setOnClickListener(v -> regisrt());
    }

    private void regisrt() {
        String email = mail.getText().toString().trim();
        String password = pass.getText().toString().trim();

        // Проверка на пустые поля
        if (TextUtils.isEmpty(email)) {
            mail.setError("Введите email");
            mail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            pass.setError("Введите пароль");
            pass.requestFocus();
            return;
        }

        // Проверка длины пароля (минимум 8 символов)
        if (password.length() < 8) {
            pass.setError("Пароль должен быть не менее 8 символов");
            pass.requestFocus();
            return;
        }

        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Успешная регистрация
                        FirebaseUser user = firebaseAuth.getCurrentUser();
                        Toast.makeText(this, "Регистрация успешна! Email: " + user.getEmail(), Toast.LENGTH_SHORT).show();

                        // Переход на главную активность (например, MainActivity)
                        Intent intent = new Intent(registr.this, MainActivity.class);
                        startActivity(intent);
                        finish(); // Закрываем LoginActivity
                    } else {
                        // Ошибка регистрации
                        String errorMessage = task.getException() != null ?
                                task.getException().getMessage() :
                                "Ошибка регистрации";
                        Toast.makeText(this, "Ошибка: " + errorMessage, Toast.LENGTH_LONG).show();
                    }
                });
    }
}









