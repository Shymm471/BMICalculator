package com.example.bmicalculator;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private static final String TAG = ResultActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView detailResultText = findViewById(R.id.detailResultText);
        Button shareButton = findViewById(R.id.shareButton);

        String summary = getIntent().getStringExtra("EXTRA_SUMMARY");
        if (summary != null) {
            detailResultText.setText(summary);
            Log.d(TAG, "Menerima data intent: " + summary);
        }

        shareButton.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Hasil Cek BMI Saya:\n" + summary);
            startActivity(Intent.createChooser(shareIntent, "Bagikan hasil melalui"));
        });
    }
}
