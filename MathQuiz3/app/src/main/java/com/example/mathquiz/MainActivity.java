package com.example.mathquiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {


    private TextView tvNumber1;
    private TextView tvNumber2;
    private TextView tvResultat;

    private Button btnAddition;
    private Button btnSoustraction;
    private Button btnMultiplication;
    private Button btnGenerer;

    private int nombre1;
    private int nombre2;


    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        random = new Random();

        tvNumber1 = findViewById(R.id.tvNumber1);
        tvNumber2 = findViewById(R.id.tvNumber2);
        tvResultat = findViewById(R.id.tvResultat);

        btnAddition = findViewById(R.id.btnAddition);
        btnSoustraction = findViewById(R.id.btnSoustraction);
        btnMultiplication = findViewById(R.id.btnMultiplication);
        btnGenerer = findViewById(R.id.btnGenerer);

        genererNombres();


        btnAddition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer('+');
            }
        });

        btnSoustraction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer('-');
            }
        });

        btnMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer('*');
            }
        });

        btnGenerer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                genererNombres();

                tvResultat.setText(R.string.resultat_initial);
            }
        });
    }



    private void genererNombres() {

        nombre1 = random.nextInt(889) + 111;
        nombre2 = random.nextInt(889) + 111;

        tvNumber1.setText(String.valueOf(nombre1));
        tvNumber2.setText(String.valueOf(nombre2));
    }

    private void calculer(char operation) {
        int resultat = 0;

        switch (operation) {
            case '+':
                resultat = nombre1 + nombre2;
                break;
            case '-':
                resultat = nombre1 - nombre2;
                break;
            case '*':
                resultat = nombre1 * nombre2;
                break;
        }


        tvResultat.setText(getString(R.string.resultat_format, resultat));
    }
}