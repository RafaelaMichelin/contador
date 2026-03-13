package com.rafaela.contador;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //Define as variáveis globais(objetos de tela)

    private int contador = 0;
    private TextView tvContador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Vincula os componentes XML com o Java
        tvContador = findViewById(R.id.tvContador);

        Button btnInc = findViewById(R.id.btnIncrementar);
        Button btnDec = findViewById(R.id.btnDecrementar);

        //Evento de click para incrementar
        btnInc.setOnClickListener(v -> {
        contador++;
        atualizarInterface();

        });

        btnDec.setOnClickListener(v->{
            if(contador>0){
                contador--;
                atualizarInterface();
            }
        });
    }
}