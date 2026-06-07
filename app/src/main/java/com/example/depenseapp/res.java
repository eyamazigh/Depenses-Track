package com.example.depenseapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class res extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.resu);

        // Assuming your budget value (replace this with your actual logic)
        int budget = -100;

        // Get the references for ImageView and TextView
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) ImageView imageViewBudget = findViewById(R.id.imageViewBudget);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView textViewMessage = findViewById(R.id.textViewMessage);

        // Set the image based on the budget condition
        if (budget > 0) {
            imageViewBudget.setImageResource(R.drawable.posbud);
            textViewMessage.setText("We are safe!"); // Set your message here
        } else {
            imageViewBudget.setImageResource(R.drawable.nobud);
            textViewMessage.setText("OOPS! We are about to be broken"); // Set your message here
        }
    }
}
