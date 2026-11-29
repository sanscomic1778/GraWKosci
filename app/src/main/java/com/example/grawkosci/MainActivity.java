package com.example.grawkosci;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ImageView[] kosci;
    private TextView DrawResult;
    private TextView GameResult;
    private Button btnThrow;
    private Button btnReset;
    private int wynikGry = 0;
    private final Random random = new Random();
    private final int[] grafikiKosci = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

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
        kosci = new ImageView[]{
                findViewById(R.id.dice1),
                findViewById(R.id.dice2),
                findViewById(R.id.dice3),
                findViewById(R.id.dice4),
                findViewById(R.id.dice5)
        };
        DrawResult = findViewById(R.id.DrawResult);
        GameResult = findViewById(R.id.GameResult);
        btnThrow = findViewById(R.id.btnThrow);
        btnReset = findViewById(R.id.btnReset);

        btnThrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                losujKosci();
            }
        });
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                wynikGry = 0;
                for (int i = 0; i < 5; i++) {
                    kosci[i].setImageResource(R.drawable.question);
                }
                DrawResult.setText("Wynik tego losowania: 0");
                GameResult.setText("Wynik gry: 0");
            }
        });
    }
    private void losujKosci() {
        int[] wyniki = new int[5];
        int[] wystapienia = new int[6];
        for (int i = 0; i < 5; i++) {
            wyniki[i] = random.nextInt(6) + 1;
            kosci[i].setImageResource(grafikiKosci[wyniki[i] - 1]);
            wystapienia[wyniki[i] - 1]++;
        }
        int wynikLosowania = 0;
        for (int i = 0; i < 6; i++) {
            if (wystapienia[i] >= 2) {
                wynikLosowania += (i + 1) * wystapienia[i];
            }
        }
        wynikGry += wynikLosowania;
        DrawResult.setText("Wynik tego losowania: " + wynikLosowania);
        GameResult.setText("Wynik gry: " + wynikGry);
    }
}