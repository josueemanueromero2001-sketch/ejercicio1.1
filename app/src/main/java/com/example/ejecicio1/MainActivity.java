package com.example.ejecicio1;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText numero1, numero2;
    private Button btnsuma, btnresta, btndivision, btnmultiplicacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincular vistas
        numero1 = findViewById(R.id.numero1);
        numero2 = findViewById(R.id.numero2);

        btnsuma = findViewById(R.id.btnsuma);
        btnresta = findViewById(R.id.btnresta);
        btnmultiplicacion = findViewById(R.id.btnmultiplicacion);
        btndivision = findViewById(R.id.btndivision);

        // Listener común para todos los botones
        View.OnClickListener operacionesListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validar que los campos no estén vacíos
                if (numero1.getText().toString().isEmpty() || numero2.getText().toString().isEmpty()) {
                    if (numero1.getText().toString().isEmpty())
                        numero1.setError("Ingresa un número");
                    if (numero2.getText().toString().isEmpty())
                        numero2.setError("Ingresa un número");
                    return;
                }

                // Determinar la operación
                String operacion = "";
                if (v == btnsuma) operacion = "suma";
                else if (v == btnresta) operacion = "resta";
                else if (v == btnmultiplicacion) operacion = "multiplicacion";
                else if (v == btndivision) operacion = "division";

                // Crear Intent para enviar los datos a ActivitySegunda
                Intent intent = new Intent(MainActivity.this, ActivitySegunda.class);
                intent.putExtra("numero1", numero1.getText().toString());
                intent.putExtra("numero2", numero2.getText().toString());
                intent.putExtra("operacion", operacion);
                startActivity(intent);
            }
        };

        // Asignar listener a los botones
        btnsuma.setOnClickListener(operacionesListener);
        btnresta.setOnClickListener(operacionesListener);
        btnmultiplicacion.setOnClickListener(operacionesListener);
        btndivision.setOnClickListener(operacionesListener);
    }
}