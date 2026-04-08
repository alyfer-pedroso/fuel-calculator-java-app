package com.example.fuel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText etGasolinePrice, etAlcoholPrice;
    Button btnCalculate;
    LinearLayout cardResult;
    TextView tvResult, tvRatio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
            systemBars.left + 24,
            systemBars.top + 32,
            systemBars.right + 24,
            systemBars.bottom + 32
            );
            return insets;
        });

        etGasolinePrice = findViewById(R.id.etGasolinePrice);
        etAlcoholPrice  = findViewById(R.id.etAlcoholPrice);
        btnCalculate    = findViewById(R.id.btnCalculate);
        cardResult      = findViewById(R.id.cardResult);
        tvResult        = findViewById(R.id.tvResult);
        tvRatio         = findViewById(R.id.tvRatio);

        btnCalculate.setOnClickListener(v -> calculate());
    }

    @SuppressLint("SetTextI18n")
    private void calculate() {
        String g = etGasolinePrice.getText().toString();
        String a = etAlcoholPrice.getText().toString();

        if (g.isEmpty() || a.isEmpty()) {
           Toast.makeText(this, "Please fill in all fields with a valid value!", Toast.LENGTH_SHORT).show();
           return;
        }

        double gasoline = Double.parseDouble(g);
        double alcohol  = Double.parseDouble(a);

        if (gasoline <= 0 || alcohol <= 0) {
            Toast.makeText(this, "The values must be greater than zero!", Toast.LENGTH_LONG).show();
            return;
        }

        double ratio = (alcohol / gasoline) * 100;
        String ratioStr = String.format(Locale.US, "%.1f", ratio);

        if (ratio <= 70) {
            tvResult.setText("Fill up with Alcohol");
        } else {
            tvResult.setText("Fill up with Gasoline");
        }

        tvRatio.setText("Ratio: " + ratioStr + "% (> 70% = Gasoline is better)");
        cardResult.setVisibility(View.VISIBLE);
        hideKeyboard();
    }

    private void hideKeyboard() {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(btnCalculate.getWindowToken(), 0);
    }
}