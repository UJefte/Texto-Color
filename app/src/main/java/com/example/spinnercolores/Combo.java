package com.example.spinnercolores;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

public class Combo extends Activity {
    Spinner comboNC;
    EditText et1;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.vista);

        comboNC = findViewById(R.id.comboopciones);
        et1 = findViewById(R.id.textocambio);

        String colores[] = {"Rojo", "Verde", "Azul"};
        ArrayAdapter<String> ad = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, colores);
        comboNC.setAdapter(ad);

        comboNC.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                cambiarColor(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    public void cambiarColor(int posicion) {
        int color;

        switch(posicion) {
            case 0: // Rojo
                color = Color.RED;
                break;
            case 1: // Verde
                color = Color.GREEN;
                break;
            case 2: // Azul
                color = Color.BLUE;
                break;
            default:
                color = Color.BLACK;
        }

        et1.setTextColor(color);
    }
}
