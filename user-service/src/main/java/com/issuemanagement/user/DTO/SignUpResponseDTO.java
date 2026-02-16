package com.issuemanagement.user.DTO;

/**
 * DTO for sign-up response.
 * Contains confirmation message and newly created user details.
 */
public class SignUpResponseDTO {
    private String message;
    private UserDetailsDTO user;

    public SignUpResponseDTO() {
    }

    public SignUpResponseDTO(String message, UserDetailsDTO user) {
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
