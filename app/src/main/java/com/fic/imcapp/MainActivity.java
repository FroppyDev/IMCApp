package com.fic.imcapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnCalcularIMC = findViewById(R.id.btnCalcularIMC);
        TextView tvIMC = findViewById(R.id.tvIMC);
        EditText etPeso = findViewById(R.id.etPeso);
        EditText etAltura = findViewById(R.id.etAltura);

        btnCalcularIMC.setOnClickListener(view -> {

            String clasificacion = "";

            if (ValidarCampo(etPeso) && ValidarCampo(etAltura)){
                try {
                    double peso = Double.parseDouble(etPeso.getText().toString());
                    double altura = Double.parseDouble(etAltura.getText().toString());
                    double imc = CalcularIMC(peso, altura);

                    clasificacion = ClasificarIMC(imc);

                    tvIMC.setText(String.format("Su IMC es de %.2f kg/m2, lo que lo clasifica como (%s)", imc, clasificacion));
                } catch (Exception e){
                    Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
                }

            }

        });



    }

    private String ClasificarIMC(double imc) {

        if (imc < 18.5){
            return "Bajo peso";
        } else if (imc >= 18.5 && imc <= 24.9){
            return "Normal";
        } else if (imc >= 25 && imc <= 29.9){
            return "Sobrepeso";
        } else if (imc >= 30 && imc <= 34.9){
            return "Obesidad grado 1";
        } else if (imc >= 35 && imc <= 39.9){
            return "Obesidad grado 2";
        } else {
            return "Obesidad grado 3";
        }

    }

    private double CalcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    private boolean ValidarCampo(EditText campo) {

        if (campo.getText().toString().isEmpty()) {
            campo.setError("Campo requerido");
            return false;
        } else {
            return true;
        }
    }
}