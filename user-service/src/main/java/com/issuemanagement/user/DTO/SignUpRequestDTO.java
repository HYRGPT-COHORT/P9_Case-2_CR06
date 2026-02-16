package com.issuemanagement.user.DTO;

import com.issuemanagement.user.entity.User.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for user sign-up request.
 * Captures new user registration details with validation.
 */
public class SignUpRequestDTO {
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    private String profile; // URL to profile image

    @NotNull(message = "Role is required (OWNER or ASSIGNEE)")
    private UserRole role;

    public SignUpRequestDTO() {
    }

    public SignUpRequestDTO(String name, String email, String password, String profile, UserRole role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.profile = profile;
        this.role = role;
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

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
