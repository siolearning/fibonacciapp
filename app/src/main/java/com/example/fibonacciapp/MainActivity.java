package com.example.fibonacciapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private TextView tvFibonacci;
    private Button btnAvance, btnRetroceso;

    private int posicion = 1;
    private HashMap<Integer, Integer> memo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvFibonacci = findViewById(R.id.tvFibonacci);
        btnAvance = findViewById(R.id.btnAvance);
        btnRetroceso = findViewById(R.id.btnRetroceso);

        memo = new HashMap<>();

        tvFibonacci.setText(String.valueOf(fibonacci(posicion)));

        btnAvance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                posicion++;
                tvFibonacci.setText(String.valueOf(fibonacci(posicion)));
            }
        });

        btnRetroceso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (posicion > 1) {
                    posicion--;
                    tvFibonacci.setText(String.valueOf(fibonacci(posicion)));
                }
            }
        });
    }

    private int fibonacci(int n) {
        if (n == 1 || n == 2) return 1;
        if (memo.containsKey(n)) return memo.get(n);

        int resultado = fibonacci(n - 1) + fibonacci(n - 2);
        memo.put(n, resultado);
        return resultado;
    }
}
