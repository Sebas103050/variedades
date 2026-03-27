package com.example.variedades;

import android.os.Bundle;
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

public class MainActivity extends AppCompatActivity {

    private EditText n1, n2;
    private Button btnSuma, btnResta, btnMultiplicar, btnDividir;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar vistas
        n1 = findViewById(R.id.txt1);
        n2 = findViewById(R.id.txt2);
        btnSuma = findViewById(R.id.btnsuma);
        btnResta = findViewById(R.id.btnresta);
        btnMultiplicar = findViewById(R.id.btnmultiplicar);
        btnDividir = findViewById(R.id.btndividir);
        tvResultado = findViewById(R.id.tvResultadoMat);

        // Configurar listeners
        btnSuma.setOnClickListener(v -> realizarOperacion("suma"));
        btnResta.setOnClickListener(v -> realizarOperacion("resta"));
        btnMultiplicar.setOnClickListener(v -> realizarOperacion("multiplicar"));
        btnDividir.setOnClickListener(v -> realizarOperacion("dividir"));
    }

    private void realizarOperacion(String operacion) {
        String s1 = n1.getText().toString().trim();
        String s2 = n2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double num1 = Double.parseDouble(s1);
            double num2 = Double.parseDouble(s2);
            double resultado = 0;
            String simbolo = "";

            switch (operacion) {
                case "suma":
                    resultado = num1 + num2;
                    simbolo = "+";
                    break;
                case "resta":
                    resultado = num1 - num2;
                    simbolo = "-";
                    break;
                case "multiplicar":
                    resultado = num1 * num2;
                    simbolo = "*";
                    break;
                case "dividir":
                    if (num2 == 0) {
                        Toast.makeText(this, "No se puede dividir por cero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    resultado = num1 / num2;
                    simbolo = "/";
                    break;
            }

            // Formatear el valor del resultado para quitar decimales si es entero
            String valorFormateado = (resultado == (long) resultado) 
                ? String.format(Locale.getDefault(), "%d", (long) resultado) 
                : String.format(Locale.getDefault(), "%.2f", resultado);

            // Mostrar resultado usando el recurso de string
            tvResultado.setText(getString(R.string.resultado_texto, valorFormateado));
            
            // Mostrar Toast informativo
            String toastMsg = String.format(Locale.getDefault(), "%.2f %s %.2f = %s", num1, simbolo, num2, valorFormateado);
            Toast.makeText(this, toastMsg, Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese valores numéricos válidos", Toast.LENGTH_SHORT).show();
        }
    }
}