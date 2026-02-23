package com.example.figma;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Logiin extends AppCompatActivity {

    private Button lodin;
    private EditText email, pass;
    private TextView reg;
    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_logiin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        reg = findViewById(R.id.textView5);
        email = findViewById(R.id.editTextTextEmailAddress2);
        pass = findViewById(R.id.editTextNumberPassword2);
        lodin = findViewById(R.id.button3);

        firebaseAuth = FirebaseAuth.getInstance();


        reg.setOnClickListener(v1 -> {
            Intent intent1 = new Intent(Logiin.this, zagrrr.class);
            startActivity(intent1);
        });


        lodin.setOnClickListener(v -> loginn());

    }

    public void loginn(){

            String emailStr = email.getText().toString().trim();
            String passStr = pass.getText().toString().trim();

            // Проверка на пустые поля
            if (TextUtils.isEmpty(emailStr)) {
                email.setError("Введите email");
                email.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(passStr)) {
                pass.setError("Введите пароль");
                pass.requestFocus();
                return;
            }

            // Попытка входа в систему
            firebaseAuth.signInWithEmailAndPassword(emailStr, passStr)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            // Успешный вход
                            FirebaseUser user = firebaseAuth.getCurrentUser();
                            Toast.makeText(this, "Вход выполнен! Email: " + user.getEmail(), Toast.LENGTH_SHORT).show();

                            // Переход на главную активность
                            Intent intent = new Intent(Logiin.this, MainActivity.class);
                            startActivity(intent);
                            finish(); // Закрываем LogiinActivity
                        } else {
                            // Ошибка входа
                            String errorMessage = task.getException() != null
                                    ? task.getException().getMessage()
                                    : "Ошибка входа";
                            Toast.makeText(this, "Ошибка: " + errorMessage, Toast.LENGTH_LONG).show();
                        }
                    });
        }
    }

