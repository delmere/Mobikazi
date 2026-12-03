package com.example.mobikazi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

/**
 * (iii) Displays the information the user submitted on the form.
 */
public class DisplayActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        Intent data = getIntent();

        TextView tvName = findViewById(R.id.tvName);
        TextView tvPhone = findViewById(R.id.tvPhone);
        TextView tvAddress = findViewById(R.id.tvAddress);
        TextView tvEducation = findViewById(R.id.tvEducation);

        tvName.setText("Name: " + valueOf(data, "name"));
        tvPhone.setText("Phone: " + valueOf(data, "phone"));
        tvAddress.setText("Address: " + valueOf(data, "address"));
        tvEducation.setText("Education: " + valueOf(data, "education"));

        // (iv) Intent that opens the questionnaire screen
        Button btnQuestionnaire = findViewById(R.id.btnQuestionnaire);
        btnQuestionnaire.setOnClickListener(v -> {
            Intent intent = new Intent(DisplayActivity.this, QuestionnaireActivity.class);
            startActivity(intent);
        });
    }

    private static String valueOf(Intent data, String key) {
        String value = data.getStringExtra(key);
        return value == null ? "-" : value;
    }
}
