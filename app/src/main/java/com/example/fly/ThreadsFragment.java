package com.example.fly;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import java.util.UUID;

/**
 * ThreadsFragment - Displays community discussion threads
 * Users can view, create, like, and reply to threads
 */
public class ThreadsFragment extends Fragment implements ThreadAdapter.OnThreadClickListener {

    // View references
    private RecyclerView rvThreads;
    private FloatingActionButton fabNewThread;
    private TextView tvEmptyState;

    // Adapter for the RecyclerView
    private ThreadAdapter threadAdapter;

    // List of threads
    private List<Thread> threadList;

    // Firebase Auth
    private FirebaseAuth mAuth;

    /**
     * Required empty constructor
     */
    public ThreadsFragment() {
        // Required empty public constructor
    }

    /**
     * Creates a new instance of ThreadsFragment
     */
    public static ThreadsFragment newInstance() {
        return new ThreadsFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_threads, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Initialize views
        initViews(view);

        // Load threads
        loadThreads();

        // Setup RecyclerView
        setupRecyclerView();

        // Setup FAB click listener
        setupFabListener();
    }

    /**
     * Initialize view references
     */
    private void initViews(View view) {
        rvThreads = view.findViewById(R.id.rv_threads);
        fabNewThread = view.findViewById(R.id.fab_new_thread);
        tvEmptyState = view.findViewById(R.id.tv_empty_threads);
    }

    /**
     * Load sample threads
     */
    private void loadThreads() {
        threadList = new ArrayList<>();

        long now = System.currentTimeMillis();

        threadList.add(new Thread(
                UUID.randomUUID().toString(),
                "user1",
                "John Traveler",
                "Best time to visit Paris?",
                "I'm planning a trip to Paris next month. What's the best time to visit and any must-see places? Looking for recommendations from experienced travelers!",
                now - 3600000,
                5,
                12
        ));

        threadList.add(new Thread(
                UUID.randomUUID().toString(),
                "user2",
                "Sarah Adventures",
                "Tips for long-haul flights",
                "Just booked a 14-hour flight to Tokyo! Any tips for surviving long flights? What do you usually bring to stay comfortable?",
                now - 7200000,
                8,
                24
        ));

        threadList.add(new Thread(
                UUID.randomUUID().toString(),
                "user3",
                "Mike Wanderer",
                "Airport lounge recommendations",
                "Which airport lounges offer the best value? I'm considering getting a lounge membership for my frequent travels.",
                now - 86400000,
                3,
                7
        ));

        threadList.add(new Thread(
                UUID.randomUUID().toString(),
                "user4",
                "Emma Explorer",
                "Traveling with kids - advice needed",
                "First time traveling internationally with my 2 kids (ages 5 and 8). Any tips on keeping them entertained and managing the journey smoothly?",
                now - 172800000,
                15,
                31
        ));

        threadList.add(new Thread(
                UUID.randomUUID().toString(),
                "user5",
                "David Flyer",
                "Best travel apps in 2026",
                "What are your must-have travel apps? Looking for flight tracking, translation, currency conversion, and local guides. Share your favorites!",
                now - 259200000,
                22,
                45
        ));

        updateEmptyState();
    }

    /**
     * Setup RecyclerView with adapter
     */
    private void setupRecyclerView() {
        threadAdapter = new ThreadAdapter(threadList, this);
        rvThreads.setLayoutManager(new LinearLayoutManager(getContext()));
        rvThreads.setAdapter(threadAdapter);
    }

    /**
     * Setup FAB click listener for creating new thread
     */
    private void setupFabListener() {
        fabNewThread.setOnClickListener(v -> showNewThreadDialog());
    }

    /**
     * Show dialog to create a new thread
     */
    private void showNewThreadDialog() {
        // Check Firebase user first, then local user
        FirebaseUser firebaseUser = mAuth.getCurrentUser();
        LocalUser localUser = LocalUserManager.getInstance().getCurrentUser();

        if (firebaseUser == null && localUser == null) {
            Toast.makeText(getContext(), "Please login to create a thread", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create dialog view
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_new_thread, null);
        EditText etTitle = dialogView.findViewById(R.id.et_thread_title);
        EditText etContent = dialogView.findViewById(R.id.et_thread_content);

        new AlertDialog.Builder(getContext())
                .setTitle("Create New Thread")
                .setView(dialogView)
                .setPositiveButton("Post", (dialog, which) -> {
                    String title = etTitle.getText().toString().trim();
                    String content = etContent.getText().toString().trim();

                    if (title.isEmpty() || content.isEmpty()) {
                        Toast.makeText(getContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Create new thread with appropriate user
                    createNewThread(title, content, firebaseUser, localUser);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    /**
     * Create a new thread and add to list
     */
    private void createNewThread(String title, String content, FirebaseUser firebaseUser, LocalUser localUser) {
        String oderId;
        String userName;

        if (firebaseUser != null) {
            oderId = firebaseUser.getUid();
            userName = firebaseUser.getDisplayName();
            if (userName == null || userName.isEmpty()) {
                userName = firebaseUser.getEmail() != null ? firebaseUser.getEmail().split("@")[0] : "Anonymous";
            }
        } else {
            oderId = localUser.getId();
            userName = localUser.getDisplayName();
        }

        Thread newThread = new Thread(
                UUID.randomUUID().toString(),
                oderId,
                userName,
                title,
                content,
                System.currentTimeMillis(),
                0,
                0
        );

        threadList.add(0, newThread);
        threadAdapter.notifyItemInserted(0);
        rvThreads.scrollToPosition(0);

        updateEmptyState();

        Toast.makeText(getContext(), "Thread posted successfully!", Toast.LENGTH_SHORT).show();
    }

    /**
     * Update empty state visibility
     */
    private void updateEmptyState() {
        if (threadList == null || threadList.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvThreads.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvThreads.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onThreadClick(Thread thread) {
        Toast.makeText(getContext(), "Opening: " + thread.getTitle(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onLikeClick(Thread thread, int position) {
        if (thread.isLikedByUser()) {
            thread.setLikedByUser(false);
            thread.setLikesCount(thread.getLikesCount() - 1);
        } else {
            thread.setLikedByUser(true);
            thread.setLikesCount(thread.getLikesCount() + 1);
        }
        threadAdapter.notifyItemChanged(position);
    }

    @Override
    public void onReplyClick(Thread thread) {
        Toast.makeText(getContext(), "Reply to: " + thread.getTitle(), Toast.LENGTH_SHORT).show();
    }
}
