package com.example.tripplanningapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.AdapterView;
import android.widget.Button;
import android.content.SharedPreferences;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tripplanningapp.Item.Trip;
import com.example.tripplanningapp.Item.mackupTrip;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    AdapterTrip adapter;
    ArrayList<Trip> trips;
    Button btnAdd;
    EditText edtSearch;
    ActivityResultLauncher<Intent> editTripLauncher;
    ActivityResultLauncher<Intent> addTripLauncher;
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor tripEditor;
    private Gson gson;
    private static final String SHARED = "dataTrip";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        sharedPreferences = getSharedPreferences("prefTrip", MODE_PRIVATE);
        tripEditor = sharedPreferences.edit();
        gson = new Gson();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerView);
       loadTrips();
       if(trips.isEmpty()){
           trips = new ArrayList<>(new mackupTrip().getAllTrips());
       }
        adapter = new AdapterTrip(trips, new AdapterTrip.OnItemClickListener() {


            @Override
            public void onItemClick(int position) {

                    Trip trip = trips.get(position);
                    Intent intent = new Intent(MainActivity.this, EditTaskActivity.class);

                  intent.putExtra("tripName", trip.getTripName());
                    intent.putExtra("tripLocation", trip.getLocation());
                    intent.putExtra("tripDate", trip.getDate().getTime());
                    intent.putExtra("IsVisited", trip.isVisited());
                    intent.putExtra("position", position);
                  editTripLauncher.launch(intent);



            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);



    addTripLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
            Intent data = result.getData();
            String name = data.getStringExtra("tripName");
            String location = data.getStringExtra("tripLocation");
            long result_of_milli = data.getLongExtra("tripDate", 0);
            boolean isVisited = data.getBooleanExtra("IsVisited", false);
            Trip trip = new Trip(name, new Date(result_of_milli), location, isVisited);
            trips.add(trip);
            adapter.notifyItemInserted(trips.size() - 1);
            saveTrips();
            Toast.makeText(this, "Add The trip successfuly!", Toast.LENGTH_SHORT).show();
        }
    }
    );

        editTripLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if(result.getResultCode() == RESULT_OK && result.getData() != null){
                Intent data = result.getData();
                int position = data.getIntExtra("position", -1);
                Trip trip = new Trip(data.getStringExtra("tripName"), new Date(data.getLongExtra("tripDate", 0)), data.getStringExtra("tripLocation"), data.getBooleanExtra("IsVisited", false));
                  trips.set(position, trip);
                adapter.notifyItemChanged(position);
                saveTrips();
                Toast.makeText(this, "Update the trip successfuly!", Toast.LENGTH_SHORT).show();
            }
        });


        btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(v ->{
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            addTripLauncher.launch(intent);
        });
        edtSearch = findViewById(R.id.edtSearch);
    edtSearch.addTextChangedListener(new TextWatcher() {
        @Override
        public void afterTextChanged(Editable s) {


        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {

        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        filter(s.toString());
        }
    });

    }
    private void filter(String text){

        ArrayList<Trip> filterList = new ArrayList<>();
        String textToFind = text.toLowerCase().trim();

        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM--dd", Locale.getDefault());

        for(Trip trip : trips){
            boolean isName = trip.getTripName().toLowerCase().contains(textToFind);
            boolean isDate = false;

            try{
                Date dateInput = date.parse(textToFind);

                String tripDate = date.format(trip.getDate());
                String inputDate = date.format(dateInput);
                isDate = tripDate.equals(inputDate);
            }catch(ParseException e){
                isDate = false;
            }


            boolean isVisit = false;

            if(textToFind.equals("visited") && trip.isVisited()){
                isVisit = true;
            }else if(textToFind.equals("not visited") && !trip.isVisited()){
                isVisit = true;
            }

            if(isName || isDate || isVisit){
                filterList.add(trip);
            }
        }

        adapter.updateList(filterList);
    }

        private void loadTrips(){
          String json = sharedPreferences.getString(SHARED, null);
          ArrayList<Trip> trips_load;

          if(json != null){
            Type type = new TypeToken<ArrayList<Trip>>(){}.getType();
            trips_load = gson.fromJson(json, type);
           }else{
            trips_load = new ArrayList<>();
        }

          if(trips == null){
              trips = new ArrayList<>();
          }
          trips.clear();
          trips.addAll(trips_load);
 }

        private void saveTrips(){
          String json = gson.toJson(trips);
          tripEditor.putString(SHARED, json);
          tripEditor.apply();
  }



}