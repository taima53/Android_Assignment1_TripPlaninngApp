package com.example.tripplanningapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class AddTaskActivity extends AppCompatActivity {
    EditText edtName, edtLocation;
    Button btnSave;
    DatePicker date;
    CheckBox checkBox;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtName = findViewById(R.id.edtName);
        edtLocation = findViewById(R.id.edtlocation);
        date = findViewById(R.id.datePicker);
        checkBox = findViewById(R.id.checkBox);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v ->{
            String name = edtName.getText().toString();
            String location = edtLocation.getText().toString();
            boolean isVisited = checkBox.isChecked();

            Calendar calender = Calendar.getInstance();
            calender.set(date.getYear(), date.getMonth(), date.getDayOfMonth());
            long date_of_result = calender.getTimeInMillis();

            Intent result = new Intent();
            result.putExtra("tripName", name);
            result.putExtra("tripLocation", location);
            result.putExtra("tripDate", date_of_result);
            result.putExtra("IsVisited", isVisited);

            setResult(RESULT_OK, result);
            finish();

        });
    }
}