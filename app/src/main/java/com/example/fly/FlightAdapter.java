package com.example.fly;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * FlightAdapter - RecyclerView Adapter for displaying flights
 * Used in HomeFragment to show available flights in a list
 */
public class FlightAdapter extends RecyclerView.Adapter<FlightAdapter.FlightViewHolder> {

    // List of flights to display
    private List<Flight> flightList;

    // Listener for book button clicks
    private OnBookClickListener bookClickListener;

    /**
     * Interface for handling book button clicks
     */
    public interface OnBookClickListener {
        void onBookClick(Flight flight, int position);
    }

    /**
     * Constructor
     * @param flightList List of flights to display
     * @param listener Listener for book button clicks
     */
    public FlightAdapter(List<Flight> flightList, OnBookClickListener listener) {
        this.flightList = flightList;
        this.bookClickListener = listener;
    }

    /**
     * Called when RecyclerView needs a new ViewHolder
     * Inflates the item_flight layout
     */
    @NonNull
    @Override
    public FlightViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the item layout
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_flight, parent, false);
        return new FlightViewHolder(view);
    }

    /**
     * Called to bind data to a ViewHolder
     * Sets the flight data to the views
     */
    @Override
    public void onBindViewHolder(@NonNull FlightViewHolder holder, int position) {
        // Get the flight at this position
        Flight flight = flightList.get(position);

        // Set data to views
        holder.tvAirline.setText(flight.getAirline());
        holder.tvDeparture.setText(flight.getDepartureCity());
        holder.tvDepartureCode.setText(flight.getDepartureCode());
        holder.tvArrival.setText(flight.getArrivalCity());
        holder.tvArrivalCode.setText(flight.getArrivalCode());
        holder.tvDate.setText(flight.getDate());
        holder.tvPrice.setText(flight.getPrice());

        // Set click listener for book button
        holder.btnBook.setOnClickListener(v -> {
            if (bookClickListener != null) {
                bookClickListener.onBookClick(flight, position);
            }
        });

        // Apply item animation (slide in from bottom)
        holder.itemView.setAnimation(AnimationUtils.loadAnimation(
                holder.itemView.getContext(), android.R.anim.fade_in));
    }

    /**
     * Returns the total number of items
     */
    @Override
    public int getItemCount() {
        return flightList != null ? flightList.size() : 0;
    }

    /**
     * Update the flight list and refresh the RecyclerView
     */
    public void updateFlights(List<Flight> newFlights) {
        this.flightList = newFlights;
        notifyDataSetChanged();
    }

    /**
     * ViewHolder class - holds references to the views in each item
     */
    public static class FlightViewHolder extends RecyclerView.ViewHolder {

        // Declare view references
        TextView tvAirline, tvDeparture, tvDepartureCode;
        TextView tvArrival, tvArrivalCode, tvDate, tvPrice;
        MaterialButton btnBook;

        public FlightViewHolder(@NonNull View itemView) {
            super(itemView);

            // Initialize view references
            tvAirline = itemView.findViewById(R.id.tv_airline);
            tvDeparture = itemView.findViewById(R.id.tv_departure);
            tvDepartureCode = itemView.findViewById(R.id.tv_departure_code);
            tvArrival = itemView.findViewById(R.id.tv_arrival);
            tvArrivalCode = itemView.findViewById(R.id.tv_arrival_code);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvPrice = itemView.findViewById(R.id.tv_price);
            btnBook = itemView.findViewById(R.id.btn_book);
        }
    }
}
