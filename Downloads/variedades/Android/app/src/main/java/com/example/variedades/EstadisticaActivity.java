package com.example.variedades;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class EstadisticaActivity extends AppCompatActivity {

    private EditText etDatos;
    private Button btnOrdenar;
    private TextView tvResultadoEstadistica;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_estadistica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar vistas
        etDatos = findViewById(R.id.etDatos);
        btnOrdenar = findViewById(R.id.btnOrdenar);
        tvResultadoEstadistica = findViewById(R.id.tvResultadoEstadistica);

        btnOrdenar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ordenarDatos();
            }
        });
    }

    private void ordenarDatos() {
        String input = etDatos.getText().toString().trim();

        if (input.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese datos numéricos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Separar los datos por coma
        String[] partes = input.split(",");
        List<Double> numeros = new ArrayList<>();

        try {
            for (String parte : partes) {
                String datoLimpio = parte.trim();
                if (!datoLimpio.isEmpty()) {
                    numeros.add(Double.parseDouble(datoLimpio));
                }
            }

            if (numeros.isEmpty()) {
                Toast.makeText(this, "No se encontraron números válidos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Ordenar la lista (de menor a mayor)
            Collections.sort(numeros);

            // Mostrar el resultado
            StringBuilder resultado = new StringBuilder("Datos Ordenados: ");
            for (int i = 0; i < numeros.size(); i++) {
                double n = numeros.get(i);
                // Si el número no tiene decimales significativos, mostrarlo como entero
                if (n == (long) n) {
                    resultado.append(String.format(Locale.getDefault(), "%d", (long) n));
                } else {
                    resultado.append(String.format(Locale.getDefault(), "%.2f", n));
                }
                
                if (i < numeros.size() - 1) {
                    resultado.append(", ");
                }
            }

            tvResultadoEstadistica.setText(resultado.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Asegúrese de ingresar solo números separados por comas", Toast.LENGTH_SHORT).show();
        }
    }
}