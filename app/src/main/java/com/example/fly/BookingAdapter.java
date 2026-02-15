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
 * BookingAdapter - RecyclerView Adapter for displaying bookings
 * Used in BookingsFragment to show user's booked flights
 */
public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    // List of bookings to display
    private List<Booking> bookingList;

    // Listener for delete button clicks
    private OnDeleteClickListener deleteClickListener;

    /**
     * Interface for handling delete button clicks
     */
    public interface OnDeleteClickListener {
        void onDeleteClick(Booking booking, int position);
    }

    /**
     * Constructor
     * @param bookingList List of bookings to display
     * @param listener Listener for delete button clicks
     */
    public BookingAdapter(List<Booking> bookingList, OnDeleteClickListener listener) {
        this.bookingList = bookingList;
        this.deleteClickListener = listener;
    }

    /**
     * Called when RecyclerView needs a new ViewHolder
     * Inflates the item_booking layout
     */
    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the item layout
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    /**
     * Called to bind data to a ViewHolder
     * Sets the booking data to the views
     */
    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        // Get the booking at this position
        Booking booking = bookingList.get(position);
        Flight flight = booking.getFlight();

        // Set data to views
        holder.tvAirline.setText(flight.getAirline());
        holder.tvDeparture.setText(flight.getDepartureCity());
        holder.tvArrival.setText(flight.getArrivalCity());
        holder.tvDate.setText(flight.getDate());
        holder.tvStatus.setText(booking.getStatus());

        // Set click listener for delete button
        holder.btnDelete.setOnClickListener(v -> {
            if (deleteClickListener != null) {
                deleteClickListener.onDeleteClick(booking, position);
            }
        });

        // Apply item animation (fade in)
        holder.itemView.setAnimation(AnimationUtils.loadAnimation(
                holder.itemView.getContext(), android.R.anim.fade_in));
    }

    /**
     * Returns the total number of items
     */
    @Override
    public int getItemCount() {
        return bookingList != null ? bookingList.size() : 0;
    }

    /**
     * Update the booking list and refresh the RecyclerView
     */
    public void updateBookings(List<Booking> newBookings) {
        this.bookingList = newBookings;
        notifyDataSetChanged();
    }

    /**
     * Remove a booking at a specific position
     */
    public void removeBooking(int position) {
        if (position >= 0 && position < bookingList.size()) {
            bookingList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, bookingList.size());
        }
    }

    /**
     * ViewHolder class - holds references to the views in each item
     */
    public static class BookingViewHolder extends RecyclerView.ViewHolder {

        // Declare view references
        TextView tvAirline, tvDeparture, tvArrival, tvDate, tvStatus;
        MaterialButton btnDelete;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);

            // Initialize view references
            tvAirline = itemView.findViewById(R.id.tv_airline);
            tvDeparture = itemView.findViewById(R.id.tv_departure);
            tvArrival = itemView.findViewById(R.id.tv_arrival);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvStatus = itemView.findViewById(R.id.tv_status);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}
