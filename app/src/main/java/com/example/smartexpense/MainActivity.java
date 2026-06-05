package com.example.smartexpense;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

public class MainActivity extends AppCompatActivity {

    EditText email, password;
    Button btnLogin;
    TextView btnRegister;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        mAuth = FirebaseAuth.getInstance();

        btnLogin.setOnClickListener(v -> {

            String em = email.getText().toString().trim();
            String pw = password.getText().toString().trim();

            if(em.isEmpty() || pw.isEmpty()){
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!Patterns.EMAIL_ADDRESS.matcher(em).matches()){
                Toast.makeText(this, "Invalid email format", Toast.LENGTH_SHORT).show();
                return;
            }

            mAuth.signInWithEmailAndPassword(em, pw)
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()){
                            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                        } else {

                            String msg;

                            try {
                                throw task.getException();
                            } catch (FirebaseAuthInvalidUserException e) {
                                msg = "Account not registered. Please register first.";
                            } catch (FirebaseAuthInvalidCredentialsException e) {
                                msg = "Incorrect password.";
                            } catch (Exception e) {
                                msg = "Login failed: " + e.getMessage();
                            }

                            Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
                        }

                    });

        });

        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
        });
    }
}