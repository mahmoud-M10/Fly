package com.example.fly;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.Calendar;

/**
 * ProfileFragment - Displays user profile information
 * Supports both Firebase and Local Storage users
 */
public class ProfileFragment extends Fragment {

    // Firebase Authentication instance
    private FirebaseAuth mAuth;

    // View references
    private TextView tvUserName;
    private TextView tvUserEmail;
    private TextView tvTotalBookings;
    private TextView tvMemberSince;
    private MaterialButton btnLogout;

    /**
     * Required empty constructor
     */
    public ProfileFragment() {
        // Required empty public constructor
    }

    /**
     * Creates a new instance of ProfileFragment
     */
    public static ProfileFragment newInstance() {
        return new ProfileFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Initialize views
        initViews(view);

        // Setup user data
        setupUserData();

        // Setup logout button
        setupLogoutButton();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Update booking count when fragment becomes visible
        updateBookingCount();
    }

    /**
     * Initialize view references
     */
    private void initViews(View view) {
        tvUserName = view.findViewById(R.id.tv_user_name);
        tvUserEmail = view.findViewById(R.id.tv_user_email);
        tvTotalBookings = view.findViewById(R.id.tv_total_bookings);
        tvMemberSince = view.findViewById(R.id.tv_member_since);
        btnLogout = view.findViewById(R.id.btn_logout);
    }

    /**
     * Setup user data from Firebase or Local Storage
     */
    private void setupUserData() {
        // First check Firebase user
        FirebaseUser firebaseUser = mAuth.getCurrentUser();

        if (firebaseUser != null) {
            // Firebase user is logged in
            String displayName = firebaseUser.getDisplayName();
            if (displayName != null && !displayName.isEmpty()) {
                tvUserName.setText(displayName);
            } else {
                tvUserName.setText("User");
            }

            String email = firebaseUser.getEmail();
            if (email != null) {
                tvUserEmail.setText(email);
            }

            // Get account creation date
            long creationTimestamp = firebaseUser.getMetadata() != null ?
                    firebaseUser.getMetadata().getCreationTimestamp() : System.currentTimeMillis();
            Calendar cal = Calendar.getInstance();
            cal.setTimeInMillis(creationTimestamp);
            tvMemberSince.setText(String.valueOf(cal.get(Calendar.YEAR)));

        } else {
            // Check local user
            LocalUser localUser = LocalUserManager.getInstance().getCurrentUser();

            if (localUser != null) {
                tvUserName.setText(localUser.getDisplayName());
                tvUserEmail.setText(localUser.getEmail());

                Calendar cal = Calendar.getInstance();
                cal.setTimeInMillis(localUser.getCreatedAt());
                tvMemberSince.setText(String.valueOf(cal.get(Calendar.YEAR)));
            }
        }

        // Update booking count
        updateBookingCount();
    }

    /**
     * Update the total booking count
     */
    private void updateBookingCount() {
        int count = BookingManager.getInstance().getBookingCount();
        tvTotalBookings.setText(String.valueOf(count));
    }

    /**
     * Setup logout button click listener
     */
    private void setupLogoutButton() {
        btnLogout.setOnClickListener(v -> {
            // Sign out from Firebase
            mAuth.signOut();

            // Sign out from Local Storage
            LocalUserManager.getInstance().logout();

            // Clear all bookings
            BookingManager.getInstance().clearAllBookings();

            // Show toast message
            Toast.makeText(getContext(), "Logged out successfully!", Toast.LENGTH_SHORT).show();

            // Navigate to LoginActivity
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

            // Finish current activity
            if (getActivity() != null) {
                getActivity().finish();
            }
        });
    }
}
