package com.example.a46_02;



import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView emailView, passView, dobView, genderView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        emailView = findViewById(R.id.emailView);
        passView = findViewById(R.id.passView);
        dobView = findViewById(R.id.dobView);
        genderView = findViewById(R.id.genderView);

        String email = getIntent().getStringExtra("EMAIL");
        String password = getIntent().getStringExtra("PASSWORD");
        String dob = getIntent().getStringExtra("DOB");
        String gender = getIntent().getStringExtra("GENDER");

        emailView.setText("Email: " + email);
        passView.setText("Password: " + password);
        dobView.setText("DOB: " + dob);
        genderView.setText("Gender: " + gender);
    }
}