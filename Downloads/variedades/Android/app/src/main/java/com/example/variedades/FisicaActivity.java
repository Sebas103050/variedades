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

public class FisicaActivity extends AppCompatActivity {

    private EditText etVelocidadInicial, etAceleracion, etTiempo;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fisica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar vistas
        etVelocidadInicial = findViewById(R.id.etVelocidadInicial);
        etAceleracion = findViewById(R.id.etAceleracion);
        etTiempo = findViewById(R.id.etTiempo);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularVelocidadFinal();
            }
        });
    }

    private void calcularVelocidadFinal() {
        String sV0 = etVelocidadInicial.getText().toString().trim();
        String sA = etAceleracion.getText().toString().trim();
        String sT = etTiempo.getText().toString().trim();

        if (sV0.isEmpty() || sA.isEmpty() || sT.isEmpty()) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double v0 = Double.parseDouble(sV0);
            double a = Double.parseDouble(sA);
            double t = Double.parseDouble(sT);

            // Fórmula de cinemática: vf = v0 + a * t
            double vf = v0 + (a * t);

            tvResultado.setText(String.format(Locale.getDefault(), "Resultado: %.2f m/s", vf));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese valores numéricos válidos", Toast.LENGTH_SHORT).show();
        }
    }
}