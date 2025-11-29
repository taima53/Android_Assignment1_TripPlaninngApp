package com.example.tripplanningapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tripplanningapp.Item.Trip;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class AdapterTrip extends RecyclerView.Adapter<AdapterTrip.TripViewHolder> {
    private List<Trip> list;
    private OnItemClickListener listener;

    public AdapterTrip(List<Trip> list, OnItemClickListener listener){
        this.list = list;
        this.listener = listener;
    }

    public interface OnItemClickListener{
        void onItemClick(int position);
    }

    @NonNull
    @Override
    public AdapterTrip.TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.trip_item, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterTrip.TripViewHolder holder, int position) {
    Trip trip = list.get(position);
    holder.txtName.setText(trip.getTripName());

        SimpleDateFormat date = new SimpleDateFormat("dd/MM/yyyy");
        holder.txtDate.setText(date.format(trip.getDate()));

        holder.txtLocation.setText(trip.getLocation());

        holder.checkBoxVisited.setChecked(trip.isVisited());
        if(trip.isVisited()){
            holder.checkBoxVisited.setText("Visited");
        }else{
            holder.checkBoxVisited.setText("Not Visited");
        }
        holder.itemView.setOnClickListener(v -> {
            if(listener != null){
                listener.onItemClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void updateList(ArrayList<Trip> newList){
        list = newList;
        notifyDataSetChanged();
    }

    public  class TripViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtDate, txtLocation;
    CheckBox checkBoxVisited;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtTripName);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtLocation = itemView.findViewById(R.id.txtLocation);
            checkBoxVisited = itemView.findViewById(R.id.checkBox);


        }

    }
}
