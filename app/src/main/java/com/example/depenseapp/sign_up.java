package com.example.depenseapp;

import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class sign_up extends AppCompatActivity {
    private EditText nom;
    private EditText email;
    private EditText budget;
    private EditText mdp;
    private Button button2 ;
    boolean isPasswordVisible;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sign_up);
        nom=findViewById(R.id.nom);
        email=findViewById(R.id.email);
        budget=findViewById(R.id.budget);
        mdp=findViewById(R.id.mdp);
        button2=findViewById(R.id.button2);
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


        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nom.getText().toString().trim();
                String mail = email.getText().toString().trim();
                String password = mdp.getText().toString().trim();

                   if(name.isEmpty()){
                    nom.setError("veuillez saisie le nom");
                    nom.requestFocus();
                    return;
                }
                if(mail.isEmpty()){
                    email.setError("veuillez saisie l'email");
                    email.requestFocus();
                    return;
                }
                String budgetText = budget.getText().toString().trim();

                if (budgetText.isEmpty()) {
                    budget.setError("Veuillez saisir le budget");
                    budget.requestFocus();
                    return;
                }
                try {
                 double  budg = Double.parseDouble(budgetText);
                } catch (NumberFormatException e) {
                    budget.setError("Veuillez saisir un montant valide");
                    budget.requestFocus();
                    return;
                }

                if(password.isEmpty()){
                    mdp.setError("veuillez saisie le mot de passe");
                    mdp.requestFocus();
                    return;
                }

                if(password.length() < 6){
                    mdp.setError("le mot de passee doit etre au moins 6 caracteres");
                    mdp.requestFocus();
                    return;
                }
                Toast.makeText(getApplicationContext(), "Enregistrement avec succes !", Toast.LENGTH_SHORT).show();
            }
        });


            }
}