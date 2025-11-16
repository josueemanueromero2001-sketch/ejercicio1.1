package com.example.ejecicio1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ActivitySegunda extends AppCompatActivity {

    private TextView resultadoTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Asegúrate de que el layout coincida con el nombre que tienes en tu proyecto
        setContentView(R.layout.activity_segunda);

        // 1. Vincular TextView de resultado
        resultadoTextView = findViewById(R.id.resultadoTextView);

        // 2. Recibir los datos del Intent
        String num1Str = getIntent().getStringExtra("numero1");
        String num2Str = getIntent().getStringExtra("numero2");
        String operacion = getIntent().getStringExtra("operacion");

        // 3. Validar y procesar los datos recibidos
        procesarCalculo(num1Str, num2Str, operacion);
    }

    /**
     * Procesa los strings de entrada, realiza el cálculo y muestra el resultado o un error.
     */
    private void procesarCalculo(String num1Str, String num2Str, String operacion) {
        // Validación de datos nulos o vacíos
        if (num1Str == null || num2Str == null || operacion == null || num1Str.isEmpty() || num2Str.isEmpty()) {
            resultadoTextView.setText("Error: Faltan datos para realizar la operación.");
            return;
        }

        double num1;
        double num2;
        double resultado;

        // Intentar convertir a double (manejo de NumberFormatException)
        try {
            num1 = Double.parseDouble(num1Str);
            num2 = Double.parseDouble(num2Str);
        } catch (NumberFormatException e) {
            // Se ejecuta si los strings no son números válidos
            resultadoTextView.setText("Error: Las entradas deben ser números válidos.");
            // Imprimir el error en la consola (Logcat) para depuración
            e.printStackTrace();
            return;
        }

        // Realizar operación
        switch (operacion) {
            case "suma":
                resultado = num1 + num2;
                break;
            case "resta":
                resultado = num1 - num2;
                break;
            case "multiplicacion":
                resultado = num1 * num2;
                break;
            case "division":
                if (num2 != 0) {
                    resultado = num1 / num2;
                } else {
                    resultadoTextView.setText("Error: División por cero (0) no permitida.");
                    return;
                }
                break;
            default:
                // Si la cadena de operación no coincide con ninguna esperada
                resultadoTextView.setText("Error: Operación no reconocida.");
                return;
        }

        // Mostrar resultado
        // Formateamos el resultado a un máximo de 4 decimales para mayor limpieza
        String resultadoFormateado = String.format("%.4f", resultado);
        resultadoTextView.setText("Resultado: " + resultadoFormateado);
    }
}
