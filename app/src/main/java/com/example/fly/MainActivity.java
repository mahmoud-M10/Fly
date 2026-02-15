package com.example.fly;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * MainActivity - Main entry point of the Flight Booking App
 * Contains BottomNavigationView for navigation between fragments
 */
public class MainActivity extends AppCompatActivity {

    // Bottom Navigation View reference
    private BottomNavigationView bottomNavigationView;

    // Fragment instances
    private HomeFragment homeFragment;
    private ThreadsFragment threadsFragment;
    private BookingsFragment bookingsFragment;
    private ProfileFragment profileFragment;

    // Currently active fragment
    private Fragment activeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge display
        EdgeToEdge.enable(this);

        // Set the layout
        setContentView(R.layout.activity_main);

        // Initialize LocalUserManager
        LocalUserManager.init(this);

        // Handle system bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize fragments
        initFragments();

        // Setup bottom navigation
        setupBottomNavigation();

        // Load default fragment (Home)
        if (savedInstanceState == null) {
            loadFragment(homeFragment);
        }
    }

    /**
     * Initialize all fragment instances
     */
    private void initFragments() {
        homeFragment = HomeFragment.newInstance();
        threadsFragment = ThreadsFragment.newInstance();
        bookingsFragment = BookingsFragment.newInstance();
        profileFragment = ProfileFragment.newInstance();
    }

    /**
     * Setup bottom navigation click listeners
     */
    private void setupBottomNavigation() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set navigation item selected listener
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            // Switch fragment based on selected item
            if (itemId == R.id.nav_home) {
                loadFragment(homeFragment);
                return true;
            } else if (itemId == R.id.nav_threads) {
                loadFragment(threadsFragment);
                return true;
            } else if (itemId == R.id.nav_bookings) {
                loadFragment(bookingsFragment);
                return true;
            } else if (itemId == R.id.nav_profile) {
                loadFragment(profileFragment);
                return true;
            }

            return false;
        });

        // Set Home as default selected
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
    }

    /**
     * Load a fragment into the container with fade animation
     * @param fragment The fragment to load
     */
    private void loadFragment(Fragment fragment) {
        // Don't reload if same fragment
        if (activeFragment == fragment) {
            return;
        }

        // Get FragmentManager
        FragmentManager fragmentManager = getSupportFragmentManager();

        // Begin transaction
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // Apply fade animation for smooth transition
        transaction.setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
        );

        // Replace the fragment in the container
        transaction.replace(R.id.fragment_container, fragment);

        // Commit the transaction
        transaction.commit();

        // Update active fragment reference
        activeFragment = fragment;
    }
}