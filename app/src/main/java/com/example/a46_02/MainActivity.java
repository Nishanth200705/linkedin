package com.example.a46_02;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText email, password, dob;
    RadioGroup genderGroup;
    Button signUpBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        email = findViewById(R.id.editTextEmail);
        password = findViewById(R.id.editTextPassword);
        dob = findViewById(R.id.editTextDob);
        genderGroup = findViewById(R.id.radioGroupGender);
        signUpBtn = findViewById(R.id.buttonSignUp);

        signUpBtn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                String userEmail = email.getText().toString();
                String userPass = password.getText().toString();
                String userDob = dob.getText().toString();

                int selectedId = genderGroup.getCheckedRadioButtonId();
                RadioButton genderBtn = findViewById(selectedId);

                String gender = genderBtn.getText().toString();

                if(userEmail.isEmpty() || userPass.isEmpty() || userDob.isEmpty()){

                    Toast.makeText(getApplicationContext(),
                            "Please fill all fields",
                            Toast.LENGTH_SHORT).show();
                }

                else{

                    Intent i = new Intent(MainActivity.this, MainActivity2.class);

                    i.putExtra("EMAIL", userEmail);
                    i.putExtra("PASSWORD", userPass);
                    i.putExtra("DOB", userDob);
                    i.putExtra("GENDER", gender);

                    startActivity(i);
                }

            }
        });
    }
}