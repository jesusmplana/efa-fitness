package com.example.efa_fitness;

import android.os.Bundle;

public class Actividad {
    private final String nombre;
    private final String descripcion;
    private final int categoria; // posición en el array "categorias"

    public Actividad(String nombre, String descripcion, int categoria) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getCategoria() { return categoria; }

}