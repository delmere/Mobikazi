package com.example.mobikazi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

/**
 * (ii) Job Application Form - shown after a successful login.
 */
public class FormActivity extends Activity {

    private EditText etName, etPhone, etAddress, etEducation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        etEducation = findViewById(R.id.etEducation);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        Button btnQuit = findViewById(R.id.btnQuit);

        btnSubmit.setOnClickListener(v -> submitForm());
        btnQuit.setOnClickListener(v -> finishAffinity());
    }

    private void submitForm() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String education = etEducation.getText().toString().trim();

        if (name.isEmpty()) { etName.setError("Enter your name"); return; }
        if (phone.isEmpty()) { etPhone.setError("Enter your phone number"); return; }
        if (!phone.matches("\\+?[0-9]{9,13}")) { etPhone.setError("Enter a valid phone number (9-13 digits)"); return; }
        if (address.isEmpty()) { etAddress.setError("Enter your address"); return; }
        if (education.isEmpty()) { etEducation.setError("Enter your education"); return; }

        // (iii) Send the entered data to another screen using an Intent
        Intent intent = new Intent(FormActivity.this, DisplayActivity.class);
        intent.putExtra("name", name);
        intent.putExtra("phone", phone);
        intent.putExtra("address", address);
        intent.putExtra("education", education);
        startActivity(intent);
    }
}
