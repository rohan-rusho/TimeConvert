package com.chama81.passageiro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextHours, editTextMinutes;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTimeConvertResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextHours = findViewById(R.id.editTextHours);
        editTextMinutes = findViewById(R.id.editTextMinutes);
        btnCalculate = findViewById(R.id.btnCalculateTimeConvert);
        btnCopy = findViewById(R.id.btnCopyTimeConvert);
        btnShare = findViewById(R.id.btnShareTimeConvert);
        btnReset = findViewById(R.id.btnResetTimeConvert);
        resultCard = findViewById(R.id.resultCardTimeConvert);
        textTimeConvertResult = findViewById(R.id.textTimeConvertResult);

        resultCard.setVisibility(View.VISIBLE);
        textTimeConvertResult.setText("Total minutes will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertTime();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void convertTime() {
        String hoursStr = editTextHours.getText().toString().trim();
        String minutesStr = editTextMinutes.getText().toString().trim();

        if (hoursStr.isEmpty() && minutesStr.isEmpty()) {
            Toast.makeText(this, "Enter hours or minutes.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int hours = hoursStr.isEmpty() ? 0 : Integer.parseInt(hoursStr);
            int minutes = minutesStr.isEmpty() ? 0 : Integer.parseInt(minutesStr);

            if (hours < 0 || minutes < 0) {
                resultText = "Values must be non-negative.";
            } else {
                int totalMinutes = hours * 60 + minutes;
                resultText = "Total minutes: " + totalMinutes +
                        "\n(" + hours + "h " + minutes + "m)";
            }
            textTimeConvertResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TimeConvert Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextHours.setText("");
        editTextMinutes.setText("");
        resultText = "";
        textTimeConvertResult.setText("Total minutes will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}