package com.example.figma;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Задержка 3000 мс (3 секунды)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Переход на MainActivity
            Intent intent = new Intent(MainActivity.this, zagrrr.class);
            startActivity(intent);
            finish(); // Закрываем SplashActivity
        }, 3000);
    }
}