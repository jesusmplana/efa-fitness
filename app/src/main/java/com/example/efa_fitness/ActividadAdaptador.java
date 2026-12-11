package com.example.efa_fitness;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class ActividadAdaptador extends ArrayAdapter<Actividad> {
    private static final int[] ICONOS = {
            R.drawable.ic_cardio, R.drawable.ic_fuerza,
            R.drawable.ic_bienestar, R.drawable.ic_equipo};
    private static final int[] COLORES = {
            R.color.naranja, R.color.azul, R.color.amarillo, R.color.turquesa};

    private final String[] categorias;

    public ActividadAdaptador(Context context, List<Actividad> actividades) {
        super(context, R.layout.item_actividad, actividades);
        categorias = context.getResources().getStringArray(R.array.categorias);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_actividad, parent, false);
        }

        Actividad actividad = getItem(position);
        int categoria = actividad.getCategoria();

        ((TextView) convertView.findViewById(R.id.txtNombre)).setText(actividad.getNombre());
        ((TextView) convertView.findViewById(R.id.txtDescripcion)).setText(actividad.getDescripcion());
        ((TextView) convertView.findViewById(R.id.txtCategoria)).setText(categorias[categoria]);

        ImageView imagen = convertView.findViewById(R.id.imgCategoria);
        GradientDrawable fondo = new GradientDrawable();
        fondo.setCornerRadius(24);
        fondo.setColor(getContext().getColor(COLORES[categoria]));
        imagen.setBackground(fondo);
        imagen.setImageResource(ICONOS[categoria]);

        return convertView;
    }
}
