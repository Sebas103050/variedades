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

import java.util.Locale;

public class GeometriaActivity extends AppCompatActivity {

    private EditText etPuntoX, etPuntoY;
    private Button btnCalcularDistancia;
    private TextView tvResultadoGeometria;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_geometria);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar vistas
        etPuntoX = findViewById(R.id.etPuntoX);
        etPuntoY = findViewById(R.id.etPuntoY);
        btnCalcularDistancia = findViewById(R.id.btnCalcularDistancia);
        tvResultadoGeometria = findViewById(R.id.tvResultadoGeometria);

        btnCalcularDistancia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularDistanciaAlOrigen();
            }
        });
    }

    private void calcularDistanciaAlOrigen() {
        String sX = etPuntoX.getText().toString().trim();
        String sY = etPuntoY.getText().toString().trim();

        if (sX.isEmpty() || sY.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese ambas coordenadas", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double x = Double.parseDouble(sX);
            double y = Double.parseDouble(sY);

            // Fórmula de distancia al origen: d = sqrt(x^2 + y^2)
            double distancia = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

            tvResultadoGeometria.setText(String.format(Locale.getDefault(), "Distancia: %.2f", distancia));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese coordenadas válidas", Toast.LENGTH_SHORT).show();
        }
    }
}