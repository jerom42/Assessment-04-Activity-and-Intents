package com.example.assessment_04_butionglacbu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
public class SecondActivity extends AppCompatActivity{
    private TextView textViewGreeting;
    private TextView textViewAge;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Initialize views
        textViewGreeting = findViewById(R.id.textViewGreeting);
        textViewAge = findViewById(R.id.textViewAge);
        buttonBack = findViewById(R.id.buttonBack);

        // Get data from intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String gender = intent.getStringExtra("gender");
        String birthdate = intent.getStringExtra("birthdate"); // Get the date string

        // Set greeting with appropriate title
        String title = "";
        if (gender.equalsIgnoreCase("Female")) {
            title = "Ms. ";
        } else if (gender.equalsIgnoreCase("Male")) {
            title = "Mr. ";
        }

        textViewGreeting.setText("Hello, " + title + name + "!");

        // Calculate and display age
        int age = calculateAgeFromString(birthdate);
        textViewAge.setText("You are " + age + " years old.");

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Go back to MainActivity
                Intent backIntent = new Intent(SecondActivity.this, MainActivity.class);
                startActivity(backIntent);
                finish(); // Close current activity
            }
        });
    }

    private int calculateAgeFromString(String birthdate) {
        try {
            String[] parts = birthdate.split("/");
            int month = Integer.parseInt(parts[0]) - 1; // Calendar months are 0-based
            int day = Integer.parseInt(parts[1]);
            int year = Integer.parseInt(parts[2]);

            Calendar today = Calendar.getInstance();
            Calendar birthDate = Calendar.getInstance();
            birthDate.set(year, month, day);

            int age = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR);

            // Check if birthday has occurred this year
            if (today.get(Calendar.DAY_OF_YEAR) < birthDate.get(Calendar.DAY_OF_YEAR)) {
                age--;
            }

            return age;
        } catch (Exception e) {
            return 0; // Return 0 if there's an error parsing the date
        }
    }
}