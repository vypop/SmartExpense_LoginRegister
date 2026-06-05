package com.example.smartexpense;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends AppCompatActivity {

    EditText fullname, email, password;
    Button btnRegister, btnBack;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        fullname = findViewById(R.id.fullname);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);

        btnRegister = findViewById(R.id.btnRegister);
        btnBack = findViewById(R.id.btnBack);

        mAuth = FirebaseAuth.getInstance();

        btnBack.setOnClickListener(v -> finish());

        btnRegister.setOnClickListener(v -> {

            String name = fullname.getText().toString().trim();
            String em = email.getText().toString().trim();
            String pw = password.getText().toString().trim();

            if(name.isEmpty() || em.isEmpty() || pw.isEmpty()){
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!Patterns.EMAIL_ADDRESS.matcher(em).matches()){
                Toast.makeText(this, "Invalid email format", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!isValidPassword(pw)){
                Toast.makeText(this,
                        "Password must include uppercase, lowercase, number & symbol",
                        Toast.LENGTH_LONG).show();
                return;
            }

            mAuth.createUserWithEmailAndPassword(em, pw)
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()){
                            Toast.makeText(this, "Register Successful", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(this,
                                    "Unsuccessful: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }

                    });

        });
    }

    private boolean isValidPassword(String password) {
        String pattern = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{6,}$";
        return password.matches(pattern);
    }
}