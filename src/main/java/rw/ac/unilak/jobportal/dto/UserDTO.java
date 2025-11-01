package rw.ac.unilak.jobportal.dto;

import lombok.Data;
import rw.ac.unilak.jobportal.entity.User;

import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    private String email;
    private User.UserRole role;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public UserDTO(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.role = user.getRole();
        this.isActive = user.getIsActive();
        this.createdAt = user.getCreatedAt();
    }
}
