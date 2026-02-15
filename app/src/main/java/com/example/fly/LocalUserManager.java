package com.example.fly;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * LocalUserManager - Manages user authentication with local storage (SharedPreferences)
 * Replaces Firebase Authentication with local storage
 */
public class LocalUserManager {

    private static final String PREF_NAME = "FlyAppUsers";
    private static final String KEY_USERS = "users_list";
    private static final String KEY_CURRENT_USER = "current_user";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";

    private static LocalUserManager instance;
    private SharedPreferences sharedPreferences;
    private Gson gson;

    /**
     * Private constructor for singleton
     */
    private LocalUserManager(Context context) {
        sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    /**
     * Initialize the singleton instance
     */
    public static synchronized void init(Context context) {
        if (instance == null) {
            instance = new LocalUserManager(context);
        }
    }

    /**
     * Get the singleton instance
     */
    public static synchronized LocalUserManager getInstance() {
        if (instance == null) {
            throw new IllegalStateException("LocalUserManager not initialized. Call init() first.");
        }
        return instance;
    }

    /**
     * Register a new user
     * @return true if registration successful, false if email already exists
     */
    public boolean registerUser(String name, String email, String password) {
        List<LocalUser> users = getAllUsers();

        // Check if email already exists
        for (LocalUser user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return false; // Email already registered
            }
        }

        // Create new user
        LocalUser newUser = new LocalUser(
                generateUserId(),
                name,
                email,
                password,
                System.currentTimeMillis()
        );

        // Add to users list
        users.add(newUser);
        saveAllUsers(users);

        // Auto login after registration
        setCurrentUser(newUser);
        setLoggedIn(true);

        return true;
    }

    /**
     * Login user with email and password
     * @return true if login successful, false otherwise
     */
    public boolean loginUser(String email, String password) {
        List<LocalUser> users = getAllUsers();

        for (LocalUser user : users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                // Login successful
                setCurrentUser(user);
                setLoggedIn(true);
                return true;
            }
        }

        return false; // Invalid credentials
    }

    /**
     * Logout current user
     */
    public void logout() {
        setLoggedIn(false);
        sharedPreferences.edit().remove(KEY_CURRENT_USER).apply();
    }

    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    /**
     * Get current logged in user
     */
    public LocalUser getCurrentUser() {
        String userJson = sharedPreferences.getString(KEY_CURRENT_USER, null);
        if (userJson != null) {
            return gson.fromJson(userJson, LocalUser.class);
        }
        return null;
    }

    /**
     * Update current user's profile
     */
    public void updateCurrentUser(String name) {
        LocalUser currentUser = getCurrentUser();
        if (currentUser != null) {
            currentUser.setName(name);
            setCurrentUser(currentUser);

            // Also update in users list
            List<LocalUser> users = getAllUsers();
            for (int i = 0; i < users.size(); i++) {
                if (users.get(i).getId().equals(currentUser.getId())) {
                    users.set(i, currentUser);
                    break;
                }
            }
            saveAllUsers(users);
        }
    }

    // Private helper methods

    private void setLoggedIn(boolean loggedIn) {
        sharedPreferences.edit().putBoolean(KEY_IS_LOGGED_IN, loggedIn).apply();
    }

    private void setCurrentUser(LocalUser user) {
        String userJson = gson.toJson(user);
        sharedPreferences.edit().putString(KEY_CURRENT_USER, userJson).apply();
    }

    private List<LocalUser> getAllUsers() {
        String usersJson = sharedPreferences.getString(KEY_USERS, null);
        if (usersJson != null) {
            Type type = new TypeToken<ArrayList<LocalUser>>(){}.getType();
            return gson.fromJson(usersJson, type);
        }
        return new ArrayList<>();
    }

    private void saveAllUsers(List<LocalUser> users) {
        String usersJson = gson.toJson(users);
        sharedPreferences.edit().putString(KEY_USERS, usersJson).apply();
    }

    private String generateUserId() {
        return "user_" + System.currentTimeMillis();
    }
}
