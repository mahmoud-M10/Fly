package com.example.fly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * BookingsFragment - Displays user's booked flights
 * Users can view and cancel their bookings from this screen
 */
public class BookingsFragment extends Fragment implements BookingAdapter.OnDeleteClickListener {

    // View references
    private RecyclerView rvBookings;
    private LinearLayout emptyState;
    private TextView tvBookingCount;

    // Adapter for the RecyclerView
    private BookingAdapter bookingAdapter;

    // List of bookings
    private List<Booking> bookingList;

    /**
     * Required empty constructor
     */
    public BookingsFragment() {
        // Required empty public constructor
    }

    /**
     * Creates a new instance of BookingsFragment
     */
    public static BookingsFragment newInstance() {
        return new BookingsFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize views
        initViews(view);

        // Setup RecyclerView
        setupRecyclerView();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresh bookings when fragment becomes visible
        refreshBookings();
    }

    /**
     * Initialize view references
     */
    private void initViews(View view) {
        rvBookings = view.findViewById(R.id.rv_bookings);
        emptyState = view.findViewById(R.id.empty_state);
        tvBookingCount = view.findViewById(R.id.tv_booking_count);
    }

    /**
     * Setup RecyclerView with adapter
     */
    private void setupRecyclerView() {
        // Get bookings from BookingManager
        bookingList = BookingManager.getInstance().getBookings();

        // Create layout manager
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        rvBookings.setLayoutManager(layoutManager);

        // Create adapter with click listener
        bookingAdapter = new BookingAdapter(bookingList, this);
        rvBookings.setAdapter(bookingAdapter);

        // Update UI based on bookings
        updateEmptyState();
    }

    /**
     * Refresh bookings from BookingManager
     */
    private void refreshBookings() {
        bookingList = BookingManager.getInstance().getBookings();
        if (bookingAdapter != null) {
            bookingAdapter.updateBookings(bookingList);
        }
        updateEmptyState();
    }

    /**
     * Update UI to show/hide empty state
     */
    private void updateEmptyState() {
        int count = BookingManager.getInstance().getBookingCount();

        // Update booking count text
        tvBookingCount.setText("You have " + count + " booking" + (count != 1 ? "s" : ""));

        // Show/hide empty state and RecyclerView
        if (count == 0) {
            emptyState.setVisibility(View.VISIBLE);
            rvBookings.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            rvBookings.setVisibility(View.VISIBLE);
        }
    }

    /**
     * Called when user clicks the Delete button on a booking
     * @param booking The booking to delete
     * @param position The position in the list
     */
    @Override
    public void onDeleteClick(Booking booking, int position) {
        // Remove booking from BookingManager
        BookingManager.getInstance().removeBooking(booking);

        // Remove from adapter
        bookingAdapter.removeBooking(position);

        // Update UI
        updateEmptyState();

        // Show toast message
        Toast.makeText(getContext(),
                "Booking to " + booking.getFlight().getArrivalCity() + " cancelled",
                Toast.LENGTH_SHORT).show();
    }
}
