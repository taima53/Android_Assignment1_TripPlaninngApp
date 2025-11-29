package com.example.tripplanningapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

public class EditTaskActivity extends AppCompatActivity {
    EditText edtName, edtLocation;
    DatePicker date;
    CheckBox checkBox;
    Button btnUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtName = findViewById(R.id.edtName);
        edtLocation = findViewById(R.id.edtlocation);
        checkBox = findViewById(R.id.checkBox);
        date = findViewById(R.id.datePicker);
        btnUpdate = findViewById(R.id.btnUpdate);

        Intent intent = getIntent();
        edtName.setText(intent.getStringExtra("tripName"));
        edtLocation.setText(intent.getStringExtra("tripLocation"));
        checkBox.setChecked(intent.getBooleanExtra("IsVisited", false));

        long result_of_millis = intent.getLongExtra("tripDate", 0);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(result_of_millis);
        date.updateDate(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        btnUpdate.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent resultIntent = new Intent();

                Calendar calender = Calendar.getInstance();
                calender.set(date.getYear(), date.getMonth(), date.getDayOfMonth());
                long date_of_result = calender.getTimeInMillis();

                resultIntent.putExtra("tripName", edtName.getText().toString());
                resultIntent.putExtra("tripLocation", edtLocation.getText().toString());
                resultIntent.putExtra("tripDate", date_of_result);
                resultIntent.putExtra("IsVisited", checkBox.isChecked());
                resultIntent.putExtra("position", getIntent().getIntExtra("position", -1));
                setResult(RESULT_OK, resultIntent);
                finish();


            }

        });
    }
}