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

public class bills extends AppCompatActivity {
    private EditText bud2;
    private CalendarView date2;
    private Button btn ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bills);
        bud2=findViewById(R.id.bud2);
        date2= findViewById(R.id.calendarView2);
        btn=findViewById(R.id.btn2);


        date2.setOnClickListener(new View.OnClickListener() {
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
        CalendarView calendarView = findViewById(R.id.calendarView2);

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
        String budget = bud2.getText().toString().trim();
        String date = String.valueOf(date2.getDate());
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