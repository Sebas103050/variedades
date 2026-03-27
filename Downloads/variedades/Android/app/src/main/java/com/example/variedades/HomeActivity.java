package com.example.variedades;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class HomeActivity extends AppCompatActivity implements View.OnClickListener {

    Button mat,geo,fis,est;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent i = getIntent();
        String nombre = i.getStringExtra("nombre");
        Toast.makeText(this, "Bienvenido " + nombre, Toast.LENGTH_LONG).show();
        mat = (Button) findViewById(R.id.btnmatematicas);
        fis = (Button) findViewById(R.id.btnfisica);
        geo = (Button) findViewById(R.id.btngeometria);
        est = (Button) findViewById(R.id.btnestadistica);

        mat.setOnClickListener(this);
        fis.setOnClickListener(this);
        geo.setOnClickListener(this);
        est.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        Intent i;
       if(v.getId()==R.id.btnmatematicas){
           i = new Intent(this, MainActivity.class);
           startActivity(i);
       }
       else{
           if (v.getId()==R.id.btnfisica){
               i = new Intent(this, FisicaActivity.class);
               startActivity(i);
           }
           else{
               if (v.getId()==R.id.btngeometria){
                   i = new Intent(this, GeometriaActivity.class);
                   startActivity(i);
               }
               else{
                   i = new Intent(this, EstadisticaActivity.class);
                   startActivity(i);
               }
           }
       }
    }
}