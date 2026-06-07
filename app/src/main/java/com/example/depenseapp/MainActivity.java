package com.example.depenseapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Find ImageView by ID
        ImageView imageViewHome = findViewById(R.id.imageView4);
        ImageView imageViewHealth = findViewById(R.id.imageView5);
        ImageView imageViewBills = findViewById(R.id.imageView6);
        ImageView imageViewFun = findViewById(R.id.imageView7);
        ImageView imageViewHangout = findViewById(R.id.imageView8);
        ImageView imageViewAddCategory = findViewById(R.id.imageView9);

        // Set onClick listeners
        imageViewHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle click for Home image
                navigateToHome("activity_home.xml");
            }
        });

        imageViewHealth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle click for Health image
                navigateToHealth("activity_health.xml");
            }
        });

        imageViewBills.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle click for Bills image
                navigateToBills("activity_bills.xml");
            }
        });

        imageViewFun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle click for Fun image
                navigateToFun("activity_fun.xml");
            }
        });

        imageViewHangout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle click for Hangout image
                navigateToHangout("activity_hangout.xml");
            }
        });

        imageViewAddCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle click for Add Category image
                navigateToAdd("activity_add.xml");
            }
        });
    }


    private void navigateToHome(String home) {
        Intent intent = new Intent(this, home.class);
        intent.putExtra("home", home);
        startActivity(intent);
    }

    private void navigateToHealth(String health) {
        Intent intent = new Intent(this, health.class);
        intent.putExtra("bills", health);
        startActivity(intent);
    }

    private void navigateToBills(String bills) {
        Intent intent = new Intent(this, bills.class);
        intent.putExtra("bills", bills);
        startActivity(intent);
    }

    private void navigateToFun(String fun) {
        Intent intent = new Intent(this, fun.class);
        intent.putExtra("fun", fun);
        startActivity(intent);
    }

    private void navigateToHangout(String hang_out) {
        Intent intent = new Intent(this, hang_out.class);
        intent.putExtra("hang_out", hang_out);
        startActivity(intent);
    }
    private void navigateToAdd(String add) {
        Intent intent = new Intent(this, add.class);
        intent.putExtra("add", add);
        startActivity(intent);
    }



}
