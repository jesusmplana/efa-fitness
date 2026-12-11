package com.example.efa_fitness;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.tasks.CancellationTokenSource;

import java.util.Locale;

public class UbicacionActivity extends AppCompatActivity {


    private static final int CODIGO_PERMISO = 100;

    private FusedLocationProviderClient clienteUbicacion;

    private TextView txtLatitud;
    private TextView txtLongitud;
    private TextView txtEstado;

    private Button btnObtenerUbicacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubicacion);

        // Referencias a los elementos del XML
        txtLatitud = findViewById(R.id.txtLatitud);
        txtLongitud = findViewById(R.id.txtLongitud);
        txtEstado = findViewById(R.id.txtEstado);

        btnObtenerUbicacion =
                findViewById(R.id.btnObtenerUbicacion);

        // Inicializar el proveedor de ubicación
        clienteUbicacion =
                LocationServices.getFusedLocationProviderClient(this);

        // Botón para volver
        findViewById(R.id.btnHeader).setOnClickListener(v -> {
            finish();
        });

        // Botón para recuperar la ubicación
        btnObtenerUbicacion.setOnClickListener(v -> {
            comprobarPermisos();
        });
    }

    // COMPROBAR PERMISOS
    private void comprobarPermisos() {

        boolean permisoFino =
                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        boolean permisoAproximado =
                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        if (permisoFino || permisoAproximado) {

            obtenerUbicacion();

        } else {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    CODIGO_PERMISO
            );
        }
    }

    // OBTENER UBICACIÓN ACTUAL
    private void obtenerUbicacion() {

        txtEstado.setText("Obteniendo ubicación...");

        btnObtenerUbicacion.setEnabled(false);

        try {

            CancellationTokenSource token =
                    new CancellationTokenSource();

            clienteUbicacion.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    token.getToken()
            ).addOnSuccessListener(ubicacion -> {

                btnObtenerUbicacion.setEnabled(true);

                if (ubicacion != null) {

                    mostrarUbicacion(ubicacion);

                } else {

                    txtEstado.setText(
                            "No se pudo obtener la ubicación"
                    );

                    Toast.makeText(
                            this,
                            "Comprueba que la ubicación esté activada",
                            Toast.LENGTH_LONG
                    ).show();
                }

            }).addOnFailureListener(error -> {

                btnObtenerUbicacion.setEnabled(true);

                txtEstado.setText("Error al obtener ubicación");

                Toast.makeText(
                        this,
                        "Error: " + error.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            });

        } catch (SecurityException e) {

            btnObtenerUbicacion.setEnabled(true);

            txtEstado.setText("Permiso de ubicación denegado");
        }
    }

    // MOSTRAR COORDENADAS EN PANTALLA
    private void mostrarUbicacion(Location ubicacion) {

        double latitud = ubicacion.getLatitude();
        double longitud = ubicacion.getLongitude();

        txtLatitud.setText(
                String.format(Locale.US, "%.5f", latitud)
        );

        txtLongitud.setText(
                String.format(Locale.US, "%.5f", longitud)
        );

        txtEstado.setText(
                "Ubicación obtenida correctamente"
        );
    }

    // RESPUESTA A LA SOLICITUD DE PERMISOS
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == CODIGO_PERMISO) {

            boolean permisoFino =
                    ActivityCompat.checkSelfPermission(
                            this,
                            Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED;

            boolean permisoAproximado =
                    ActivityCompat.checkSelfPermission(
                            this,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED;

            if (permisoFino || permisoAproximado) {

                obtenerUbicacion();

            } else {

                txtEstado.setText(
                        "Permiso de ubicación denegado"
                );

                Toast.makeText(
                        this,
                        "Debes permitir el acceso a la ubicación",
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }
}