package com.example.depenseapp;

import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class log_in extends AppCompatActivity  {
    private EditText email ;
    private EditText mdp ;
    private Button button1 ;
    private boolean isPasswordVisible;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.log_in);
        email=findViewById(R.id.email);
        mdp=findViewById(R.id.mdp);
        button1=findViewById(R.id.button1);
        final EditText passwordEditText = findViewById(R.id.mdp);
        final ImageButton showPasswordButton = findViewById(R.id.imageButtonShowPassword);
        showPasswordButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toggle password visibility
                // isPasswordVisible = ! isPasswordVisible;
                int drawableId = isPasswordVisible ? R.drawable.baseline_disabled_visible_24 : R.drawable.baseline_visibility_24;
                showPasswordButton.setImageResource(drawableId);

                // Show or hide password
                passwordEditText.setTransformationMethod(
                        isPasswordVisible ? null : new PasswordTransformationMethod()
                );
            }
        });

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean isPasswordVisible = false;
                String mail = email.getText().toString().trim();
                String password = mdp.getText().toString().trim();
                if(mail.isEmpty()|| password.isEmpty()){
                    Toast.makeText(log_in.this, "the fields must be filled!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(log_in.this, "Connected!", Toast.LENGTH_SHORT).show();
                }

            }
        });


    }
}
