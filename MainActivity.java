package com.example.myapplication1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView txtNum1, txtNum2, txtResult;
    Button btnAdd, btnSub, btnMul, btnGenerate;

    int number1, number2;
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //
        setContentView(R.layout.activity_main);

        // hnaya c ce quon appelle le bonding
        txtNum1 = findViewById(R.id.txtNum1);
        txtNum2 = findViewById(R.id.txtNum2);
        txtResult = findViewById(R.id.txtResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnGenerate = findViewById(R.id.btnGenerate);

        generateNumbers();

        btnAdd.setOnClickListener(v -> {
            int r = number1 + number2;
            txtResult.setText("Résultat : " + r);
        });

        btnSub.setOnClickListener(v -> {
            int r = number1 - number2;
            txtResult.setText("Résultat : " + r);
        });

        btnMul.setOnClickListener(v -> {
            int r = number1 * number2;
            txtResult.setText("Résultat : " + r);
        });

        btnGenerate.setOnClickListener(v -> generateNumbers());
    }

    private void generateNumbers() {
        number1 = 111 + random.nextInt(889); // 111..999
        number2 = 111 + random.nextInt(889);

        txtNum1.setText(String.valueOf(number1));
        txtNum2.setText(String.valueOf(number2));
        txtResult.setText("Résultat");
    }
}
