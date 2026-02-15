package com.example.fly;

/**
 * LocalUser - Model class for locally stored user
 */
public class LocalUser {

    private String id;
    private String name;
    private String email;
    private String password;
    private long createdAt;

    /**
     * Empty constructor
     */
    public LocalUser() {
    }

    /**
     * Full constructor
     */
    public LocalUser(String id, String name, String email, String password, long createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.createdAt = createdAt;
    }

    // Getters and Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Get display name (returns name or email prefix if name is empty)
     */
    public String getDisplayName() {
        if (name != null && !name.isEmpty()) {
            return name;
        }
        if (email != null && email.contains("@")) {
            return email.split("@")[0];
        }
        return "User";
    }
}

