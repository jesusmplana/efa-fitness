package com.example.efa_fitness;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//        findViewById(R.id.btnActividades).setOnClickListener(v ->
//                startActivity(new Intent(this, ActividadesActivity.class)));
//        findViewById(R.id.btnUbicacion).setOnClickListener(v ->
//                startActivity(new Intent(this, UbicacionActivity.class)));
//        findViewById(R.id.btnAcerca).setOnClickListener(v ->
//                startActivity(new Intent(this, AcercaDeActivity.class)));
    }
}