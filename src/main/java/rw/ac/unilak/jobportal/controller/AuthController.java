package rw.ac.unilak.jobportal.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.jobportal.dto.LoginRequest;
import rw.ac.unilak.jobportal.dto.LoginResponse;
import rw.ac.unilak.jobportal.dto.UserDTO;
import rw.ac.unilak.jobportal.entity.User;
import rw.ac.unilak.jobportal.service.UserService;

@CrossOrigin(origins = "https://rwanda-jobportal-webapp.vercel.app")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    public final UserService userService;

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            User user = userService.getUserByEmail(loginRequest.getEmail());
            if (user == null || !user.getPassword().equals(loginRequest.getPassword())) {
                return ResponseEntity.badRequest().body("Invalid email or password");
            }

            if (!user.getIsActive()) {
                return ResponseEntity.badRequest().body("Account is deactivated");
            }

            String token = "jwt-token-placeholder";
            UserDTO userDTO = new UserDTO(user);

            return ResponseEntity.ok(new LoginResponse(token, userDTO, "Login successful"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error during login: " + e.getMessage());
        }
    }

    @PostMapping("register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            if (userService.existsByEmail(user.getEmail())) {
                return ResponseEntity.badRequest().body("User with this email already exists");
            }

            user.setId(null);
            User newUser = userService.createUser(user);

            if (newUser != null && newUser.getId() != null) {
                UserDTO userDTO = new UserDTO(newUser);
                String token = "jwt-token-placeholder";
                return ResponseEntity.ok(new LoginResponse(token, userDTO, "Registration successful"));
            } else {
                return ResponseEntity.badRequest().body("Failed to create user");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error during registration: " + e.getMessage());
        }
    }

    @GetMapping("me")
    public ResponseEntity<?> getCurrentUser() {
        try {
            // In a real app, you'd get user from security context
            return ResponseEntity.ok().body("Current user endpoint - implement JWT to get actual user");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error getting current user: " + e.getMessage());
        }
    }
}