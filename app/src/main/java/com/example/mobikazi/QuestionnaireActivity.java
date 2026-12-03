package com.example.mobikazi;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

/**
 * (iv) Questionnaire screen: Gender, Age and Languages spoken fluently.
 */
public class QuestionnaireActivity extends Activity {

    private RadioGroup rgGender;
    private EditText etAge, etOther;
    private CheckBox cbEnglish, cbKiswahili, cbOthers;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_questionnaire);

        rgGender = findViewById(R.id.rgGender);
        etAge = findViewById(R.id.etAge);
        cbEnglish = findViewById(R.id.cbEnglish);
        cbKiswahili = findViewById(R.id.cbKiswahili);
        cbOthers = findViewById(R.id.cbOthers);
        etOther = findViewById(R.id.etOther);
        tvResult = findViewById(R.id.tvResult);
        Button btnSubmit = findViewById(R.id.btnSubmitQuestionnaire);

        // "Specify" box is only usable when "Other" is ticked
        etOther.setEnabled(false);
        cbOthers.setOnCheckedChangeListener((button, checked) -> {
            etOther.setEnabled(checked);
            if (!checked) etOther.setText("");
        });

        btnSubmit.setOnClickListener(v -> submitQuestionnaire());
    }

    private void submitQuestionnaire() {
        int selectedId = rgGender.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show();
            return;
        }
        String gender = ((RadioButton) findViewById(selectedId)).getText().toString();

        String age = etAge.getText().toString().trim();
        if (age.isEmpty()) { etAge.setError("Enter your age"); return; }
        int ageValue = Integer.parseInt(age); // safe: input type is number, max 3 digits
        if (ageValue < 1 || ageValue > 120) { etAge.setError("Enter an age between 1 and 120"); return; }

        StringBuilder languages = new StringBuilder();
        if (cbEnglish.isChecked()) languages.append("English, ");
        if (cbKiswahili.isChecked()) languages.append("Kiswahili, ");
        if (cbOthers.isChecked()) {
            String other = etOther.getText().toString().trim();
            if (other.isEmpty()) { etOther.setError("Specify the other language"); return; }
            languages.append(other).append(", ");
        }
        if (languages.length() == 0) {
            Toast.makeText(this, "Select at least one language", Toast.LENGTH_SHORT).show();
            return;
        }
        languages.setLength(languages.length() - 2); // remove last ", "

        tvResult.setText("Questionnaire submitted\n"
                + "Gender: " + gender + "\n"
                + "Age: " + age + "\n"
                + "Languages: " + languages);
        Toast.makeText(this, "Thank you! Questionnaire submitted.", Toast.LENGTH_SHORT).show();
    }
}
