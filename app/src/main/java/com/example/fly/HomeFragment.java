package com.example.fly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;
import java.util.List;

/**
 * HomeFragment - Displays available flights
 * Users can browse flights and book them from this screen
 */
public class HomeFragment extends Fragment implements FlightAdapter.OnBookClickListener {

    // View references
    private RecyclerView rvFlights;
    private FloatingActionButton fabRefresh;
    private TextView tvWelcome;

    // Adapter for the RecyclerView
    private FlightAdapter flightAdapter;

    // List of available flights
    private List<Flight> flightList;

    // Firebase Auth
    private FirebaseAuth mAuth;

    /**
     * Required empty constructor
     */
    public HomeFragment() {
        // Required empty public constructor
    }

    /**
     * Creates a new instance of HomeFragment
     */
    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Initialize views
        initViews(view);

        // Set welcome message with user's name
        setWelcomeMessage();

        // Load sample flights
        loadFlights();

        // Setup RecyclerView
        setupRecyclerView();

        // Setup FAB click listener
        setupFabListener();
    }

    /**
     * Initialize view references
     */
    private void initViews(View view) {
        tvWelcome = view.findViewById(R.id.tv_welcome);
        rvFlights = view.findViewById(R.id.rv_flights);
        fabRefresh = view.findViewById(R.id.fab_refresh);
    }

    /**
     * Set welcome message with user's name from Firebase or Local Storage
     */
    private void setWelcomeMessage() {
        // First check Firebase user
        FirebaseUser firebaseUser = mAuth.getCurrentUser();

        if (firebaseUser != null) {
            String name = firebaseUser.getDisplayName();
            if (name != null && !name.isEmpty()) {
                tvWelcome.setText("Welcome, " + name);
            } else {
                tvWelcome.setText("Welcome, User");
            }
        } else {
            // Check local user
            LocalUser localUser = LocalUserManager.getInstance().getCurrentUser();
            if (localUser != null) {
                tvWelcome.setText("Welcome, " + localUser.getDisplayName());
            } else {
                tvWelcome.setText("Welcome, User");
            }
        }
    }

    /**
     * Load sample flight data
     * In a real app, this would come from an API
     */
    private void loadFlights() {
        flightList = new ArrayList<>();

        // Add sample flights
        flightList.add(new Flight(1, "Emirates", "New York", "JFK",
                "Dubai", "DXB", "Mar 15, 2026", "$899"));

        flightList.add(new Flight(2, "Qatar Airways", "London", "LHR",
                "Doha", "DOH", "Mar 18, 2026", "$750"));

        flightList.add(new Flight(3, "Singapore Airlines", "Los Angeles", "LAX",
                "Singapore", "SIN", "Mar 20, 2026", "$1,200"));

        flightList.add(new Flight(4, "Lufthansa", "Chicago", "ORD",
                "Frankfurt", "FRA", "Mar 22, 2026", "$680"));

        flightList.add(new Flight(5, "British Airways", "San Francisco", "SFO",
                "London", "LHR", "Mar 25, 2026", "$820"));
    }

    /**
     * Setup RecyclerView with adapter
     */
    private void setupRecyclerView() {
        flightAdapter = new FlightAdapter(flightList, this);
        rvFlights.setLayoutManager(new LinearLayoutManager(getContext()));
        rvFlights.setAdapter(flightAdapter);
    }

    /**
     * Setup FAB click listener
     */
    private void setupFabListener() {
        fabRefresh.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Flights refreshed!", Toast.LENGTH_SHORT).show();
            loadFlights();
            flightAdapter.notifyDataSetChanged();
        });
    }

    /**
     * Called when user clicks the Book button on a flight
     * @param flight The flight to book
     * @param position The position in the list
     */
    @Override
    public void onBookClick(Flight flight, int position) {
        // Add to booking manager (it creates the Booking internally)
        BookingManager.getInstance().addBooking(flight);

        // Show confirmation
        Toast.makeText(getContext(),
                "Flight booked successfully!\n" + flight.getAirline() + " - " + flight.getDate(),
                Toast.LENGTH_SHORT).show();
    }
}
