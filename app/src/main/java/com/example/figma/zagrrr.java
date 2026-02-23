package com.example.figma;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class zagrrr extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zagrrr);
        TextView skip = findViewById(R.id.textView);
        // Находим кнопку по ID
        Button next = findViewById(R.id.button);

        // Устанавливаем обработчик нажатия
        next.setOnClickListener(v -> {
            // Создаём Intent для перехода на SecondActivity
            Intent intent = new Intent(zagrrr.this, registr.class);
            startActivity(intent); // Запускаем новую активность

        });

        skip.setOnClickListener(v1 -> {
            Intent intent1 = new Intent(zagrrr.this, registr.class);
            startActivity(intent1);
        });
    }
}