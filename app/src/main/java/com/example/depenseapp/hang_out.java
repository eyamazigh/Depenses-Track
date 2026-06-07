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

public class hang_out extends AppCompatActivity {
private EditText numberf;
private EditText total;
private CalendarView calendar;
private Button btn12;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hang_out);
        numberf=findViewById(R.id.numberf);
        total=findViewById(R.id.total);
       calendar=findViewById(R.id.calendar);
       btn12=findViewById(R.id.btn12);
        btn12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveExpense();
            }
        });
    }
    public void onSaveButtonClick(View view) {
        saveExpense();
    }
    private void saveExpense() {
        // Retrieve user input
        String totalExpensesStr = total.getText().toString().trim();
        String numberOfFriendsStr = numberf.getText().toString().trim();

        if (totalExpensesStr.isEmpty() || numberOfFriendsStr.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double totalExpenses = Double.parseDouble(totalExpensesStr);
            if (totalExpenses <= 0) {
                Toast.makeText(this, "Total expenses must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid total expenses format", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int numberOfFriends = Integer.parseInt(numberOfFriendsStr);
            if (numberOfFriends <= 0) {
                Toast.makeText(this, "Number of friends must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number of friends format", Toast.LENGTH_SHORT).show();
            return;
        }


        long selectedDate = calendar.getDate();
        Date date = new Date(selectedDate);


        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String dateStr = dateFormat.format(date);

       
        String message = "Total Expenses: " + totalExpensesStr +
                "\nNumber of Friends: " + numberOfFriendsStr +
                "\nDate: " + dateStr;
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}