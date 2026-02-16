package com.issuemanagement.project.DTO;

/**
 * DTO for user details received from user-service.
 * Used to validate that a user exists before creating a project.
 */
public class UserDTO {
    private int id;
    private String name;
    private String email;
    private String profile;
    private String role;

    public UserDTO() {
    }

    public UserDTO(int id, String name, String email, String profile, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.profile = profile;
        this.role = role;
    }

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
