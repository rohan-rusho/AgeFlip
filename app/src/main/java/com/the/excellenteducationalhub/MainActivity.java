package com.the.excellenteducationalhub;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText inputBirthdate, inputTargetYear;
    private CardView resultCardAgeFlip;
    private TextView textAgeFlipResult;
    private AppCompatButton btnFindAge, btnCopyAgeFlip, btnShareAgeFlip, btnResetAgeFlip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputBirthdate = findViewById(R.id.inputBirthdate);
        inputTargetYear = findViewById(R.id.inputTargetYear);
        resultCardAgeFlip = findViewById(R.id.resultCardAgeFlip);
        textAgeFlipResult = findViewById(R.id.textAgeFlipResult);
        btnFindAge = findViewById(R.id.btnFindAge);
        btnCopyAgeFlip = findViewById(R.id.btnCopyAgeFlip);
        btnShareAgeFlip = findViewById(R.id.btnShareAgeFlip);
        btnResetAgeFlip = findViewById(R.id.btnResetAgeFlip);

        btnFindAge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findAge();
            }
        });

        btnCopyAgeFlip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResultToClipboard();
            }
        });

        btnShareAgeFlip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnResetAgeFlip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetForm();
            }
        });
    }

    private void findAge() {
        String birthdateStr = inputBirthdate.getText().toString().trim();
        String targetYearStr = inputTargetYear.getText().toString().trim();

        if (TextUtils.isEmpty(birthdateStr)) {
            inputBirthdate.setError("Enter birthdate (e.g., 2000-07-15)");
            return;
        }
        if (TextUtils.isEmpty(targetYearStr)) {
            inputTargetYear.setError("Enter target year (e.g., 2085)");
            return;
        }

        int birthYear;
        int birthMonth = 1;
        int birthDay = 1;
        int targetYear;

        try {
            String[] parts = birthdateStr.split("-");
            if (parts.length < 1) throw new Exception();
            birthYear = Integer.parseInt(parts[0]);
            if (parts.length >= 2) birthMonth = Integer.parseInt(parts[1]);
            if (parts.length >= 3) birthDay = Integer.parseInt(parts[2]);
            targetYear = Integer.parseInt(targetYearStr);
        } catch (Exception e) {
            inputBirthdate.setError("Invalid birthdate format");
            inputTargetYear.setError("Invalid target year");
            return;
        }

        int age = targetYear - birthYear;
        if (age < 0) {
            textAgeFlipResult.setText("You weren't born yet in " + targetYear + "!");
        } else {
            textAgeFlipResult.setText("Your age in " + targetYear + ": " + age + " years");
        }

        resultCardAgeFlip.setVisibility(View.VISIBLE);
        btnCopyAgeFlip.setVisibility(View.VISIBLE);
        btnShareAgeFlip.setVisibility(View.VISIBLE);
    }

    private void copyResultToClipboard() {
        String result = textAgeFlipResult.getText().toString();
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("AgeFlip Result", result);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Result copied to clipboard!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        String result = textAgeFlipResult.getText().toString();
        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, result);
        sendIntent.setType("text/plain");
        Intent shareIntent = Intent.createChooser(sendIntent, "Share via");
        startActivity(shareIntent);
        Toast.makeText(this, "Sharing result...", Toast.LENGTH_SHORT).show();
    }

    private void resetForm() {
        inputBirthdate.setText("");
        inputTargetYear.setText("");
        resultCardAgeFlip.setVisibility(View.GONE);
        btnCopyAgeFlip.setVisibility(View.GONE);
        btnShareAgeFlip.setVisibility(View.GONE);
    }
}