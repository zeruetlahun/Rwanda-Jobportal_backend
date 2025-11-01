package rw.ac.unilak.jobportal.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private UserDTO user;
    private String message;

    public LoginResponse(String token, UserDTO user, String message) {
        this.token = token;
        this.user = user;
        this.message = message;
    }
}
