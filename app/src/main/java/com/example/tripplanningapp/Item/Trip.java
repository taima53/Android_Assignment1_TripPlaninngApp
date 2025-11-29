package com.example.tripplanningapp.Item;

import java.util.Date;

public class Trip {
    private String tripName;
    private Date date;
    private boolean isVisited;
    private  String location;


    public Trip(){
    }
    public Trip(String tripName, Date date, String location, boolean isVisited){
        this.tripName = tripName;
        this.date = date;
        this.isVisited = isVisited;
        this.location = location;

    }

    public String getTripName() {
        return tripName;
    }

    public void setTripName(String tripName) {
        this.tripName = tripName;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public boolean isVisited() {
        return isVisited;
    }

    public void setVisited(boolean visited) {
        isVisited = visited;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }



    @Override
    public String toString() {
        return "Trip{" +
                "tripName='" + tripName + '\'' +
                ", date=" + date +
                ", isVisited=" + isVisited +
                ", location='" + location + '\'' +
                '}';
    }
}
