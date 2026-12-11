package com.example.efa_fitness;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ActividadesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividades);
        setTitle(R.string.titulo_actividades);
        getActionBar().setDisplayHomeAsUpEnabled(true);

        List<Actividad> actividades = cargarActividades();
        ListView lista = findViewById(R.id.listaActividades);
        lista.setAdapter(new ActividadAdaptador(this, actividades));

        // Mensaje emergente: solo informa, no pide ninguna acción
        lista.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this,
                        getString(R.string.has_pulsado, actividades.get(position).getNombre()),
                        Toast.LENGTH_SHORT).show());
    }

    private List<Actividad> cargarActividades() {
        Resources res = getResources();
        String[] nombres = res.getStringArray(R.array.nombres);
        String[] descripciones = res.getStringArray(R.array.descripciones);
        int[] categorias = res.getIntArray(R.array.categoria_inicial);

        List<Actividad> actividades = new ArrayList<>();
        for (int i = 0; i < nombres.length; i++) {
            actividades.add(new Actividad(nombres[i], descripciones[i], categorias[i]));
        }
        return actividades;
    }

    @Override
    public boolean onNavigateUp() {
        finish();
        return true;
    }
}