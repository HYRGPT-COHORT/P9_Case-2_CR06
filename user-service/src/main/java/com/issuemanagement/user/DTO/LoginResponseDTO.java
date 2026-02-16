package com.issuemanagement.user.DTO;

/**
 * DTO for login response.
 * Contains success message and authenticated user details.
 */
public class LoginResponseDTO {
    private String message;
    private UserDetailsDTO user;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String message, UserDetailsDTO user) {
        this.message = message;
        this.user = user;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public UserDetailsDTO getUser() {
        return user;
    }

    public void setUser(UserDetailsDTO user) {
        this.user = user;
    }
}
