package com.example.efa_fitness;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class AcercaDeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_acerca_de);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        // Referencias a los botones
        TextView btnHeader = findViewById(R.id.btnHeader);
        Button btnVolver = findViewById(R.id.btnVolver);

        // Botón de la flecha del encabezado
        btnHeader.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AcercaDeActivity.this,
                    MainActivity.class
            );
            startActivity(intent);
        });

        // Botón inferior Volver
        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AcercaDeActivity.this,
                    MainActivity.class
            );
            startActivity(intent);
        });

    }
}