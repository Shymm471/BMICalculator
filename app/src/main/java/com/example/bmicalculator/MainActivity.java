package com.example.bmicalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText weightInput = findViewById(R.id.weightInput);
        EditText heightInput = findViewById(R.id.heightInput);
        Button calculateButton = findViewById(R.id.calculateButton);
        TextView resultText = findViewById(R.id.resultText);

        calculateButton.setOnClickListener(v -> {

            String weightText = weightInput.getText().toString().trim();
            String heightText = heightInput.getText().toString().trim();

            if (weightText.isEmpty() || heightText.isEmpty()) {
                Toast.makeText(this, "Masukkan berat dan tinggi badan!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double weight = Double.parseDouble(weightText);
                double height = Double.parseDouble(heightText) / 100;

                if (weight <= 0 || height <= 0) {
                    Toast.makeText(this, "Masukkan angka yang valid!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double bmi = weight / (height * height);

                String category;

                if (bmi < 18.5) {
                    category = "Berat badan kurang";
                } else if (bmi < 25) {
                    category = "Berat badan normal";
                } else if (bmi < 30) {
                    category = "Berat badan berlebih";
                } else {
                    category = "Obesitas";
                }

                resultText.setText(
                        String.format(java.util.Locale.US, "BMI: %.2f\nKategori: %s", bmi, category)
                );

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Masukkan angka yang benar!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
