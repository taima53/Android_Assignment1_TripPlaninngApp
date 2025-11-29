package com.example.tripplanningapp.Item;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class mackupTrip {


    public List<Trip> getAllTrips() {
        List<Trip> trips = new ArrayList<>();
        Calendar calender = Calendar.getInstance();

        calender.set(2025, 1, 10);
        trips.add(new Trip("Eiffal Tower", calender.getTime(), "Paris, France", false));

        calender.set(2024, 3, 15);
        trips.add(new Trip("Petra", calender.getTime(), "Jordan", false));

        calender.set(2022, 6, 22);
        trips.add(new Trip("Burj Khalifa", calender.getTime(), "Dubai - UAE", true));

        calender.set(2021, 10, 8);
        trips.add(new Trip("Dead Sea", calender.getTime(), "Palestine", true));

        calender.set(2021, 2, 25);
        trips.add(new Trip("Hagia Sophia", calender.getTime(), "Istanbyl - Turkiye", false));

        return trips;
    }
}
