package com.example.variedades;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BeginActivity extends AppCompatActivity implements View.OnClickListener {

    EditText usuario;
    EditText clave;
    Button ingresar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_begin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        usuario = (EditText) findViewById(R.id.edtusuario);
        clave = (EditText) findViewById(R.id.edtclave);
        ingresar = (Button) findViewById(R.id.btningresar);
        ingresar.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if (v.getId()==R.id.btningresar){
            if(usuario.getText().toString().equalsIgnoreCase("admin")
                    && clave.getText().toString().equals("12345")){
                Intent i = new Intent(this, HomeActivity.class);
                i.putExtra("nombre", "admin");
                startActivity(i);
                this.onDestroy();

            }
            else{
                Toast.makeText(this,"Usuario Incorrecto", Toast.LENGTH_LONG).show();
            }
        }
        else{

        }
    }
}