package com.issuemanagement.user.DTO;

/**
 * DTO for user details response.
 * Contains user information returned to clients.
 * Role will be either "OWNER" or "ASSIGNEE".
 * Profile contains URL to user's profile image.
 */
public class UserDetailsDTO {
    private int id;
    private String name;
    private String email;
    private String profile; // URL to profile image
    private String role; // OWNER or ASSIGNEE

    // No-argument constructor (required by ModelMapper)
    public UserDetailsDTO() {
    }

    // All-arguments constructor
    public UserDetailsDTO(int id, String name, String email, String profile, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.profile = profile;
        this.role = role;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
