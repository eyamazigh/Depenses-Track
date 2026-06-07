package com.example.depenseapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;

public class add extends AppCompatActivity {
    private EditText name1;
    private EditText bud;
    private CalendarView calendarView5;
    private Button btn11;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);
        name1=findViewById(R.id.name1);
        bud=findViewById(R.id.bud);
        calendarView5=findViewById(R.id.calendarView5);
        btn11=findViewById(R.id.btn11);
        btn11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveExpense();
            }
        });
    }
    private void saveExpense() {
        String name = name1.getText().toString().trim();
        String budgetStr = bud.getText().toString().trim();


        if (name.isEmpty() || budgetStr.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double budget = Double.parseDouble(budgetStr);
            if (budget <= 0) {
                Toast.makeText(this, "Budget must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid budget format", Toast.LENGTH_SHORT).show();
            return;
        }

        long selectedDate = calendarView5.getDate();
        Date date = new Date(selectedDate);


        Date currentDate = new Date();
        if (date.before(currentDate)) {
            Toast.makeText(this, "Date cannot be earlier than the current date", Toast.LENGTH_SHORT).show();
            return;
        }


        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String dateStr = dateFormat.format(date);

        String message = "Name: " + name + "\nBudget: " + budgetStr + "\nDate: " + dateStr;
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}