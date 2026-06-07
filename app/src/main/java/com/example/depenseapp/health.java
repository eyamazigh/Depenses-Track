package com.example.depenseapp;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class health extends AppCompatActivity {
    private EditText bud3;
    private CalendarView date3;
    private Button btn ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health);
        bud3=findViewById(R.id.bud3);
        date3= findViewById(R.id.calendarView3);
        btn=findViewById(R.id.btn3);


        date3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDatePickerDialog();
            }
        });

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();
            }
        });
    }

    private void showDatePickerDialog() {
        CalendarView calendarView = findViewById(R.id.calendarView3);

        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                // Handle selected date change
                String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                // Do something with the selected date
            }
        });
    }

    private void saveData() {
        String budget = bud3.getText().toString().trim();
        String date = String.valueOf(date3.getDate());
        if (budget.isEmpty()) {
            Toast.makeText(getApplicationContext(), "Budget is required.", Toast.LENGTH_SHORT).show();
            return;
        } else {
            try {
                double budgetValue = Double.parseDouble(budget);
                if (budgetValue < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(getApplicationContext(), "Please enter a valid budget amount..", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        if (date.isEmpty()) {
            Toast.makeText(getApplicationContext(), "Date is required.", Toast.LENGTH_SHORT).show();
            return;
        }

        String message = "Budget: " + budget + "\nDate: " + date + " Saved.";
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
    }
}