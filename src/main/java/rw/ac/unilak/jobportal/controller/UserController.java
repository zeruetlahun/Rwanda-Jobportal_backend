package rw.ac.unilak.jobportal.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.jobportal.dto.UserDTO;
import rw.ac.unilak.jobportal.entity.User;
import rw.ac.unilak.jobportal.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "https://rwanda-jobportal-webapp.vercel.app")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    public final UserService userService;

    // Change from @PostMapping to @PostMapping("create") to match frontend
    @PostMapping("create")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            if (userService.existsByEmail(user.getEmail())) {
                return ResponseEntity.badRequest().body("User with same email already exists");
            }

            user.setId(null);
            User newUser = userService.createUser(user);

            if (newUser != null && newUser.getId() != null) {
                return ResponseEntity.ok(new UserDTO(newUser));
            } else {
                return ResponseEntity.badRequest().body("Failed to create user");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating user: " + e.getMessage());
        }
    }

    // Change from @GetMapping to @GetMapping("find-all")
    @GetMapping("find-all")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            List<UserDTO> userDTOs = users.stream()
                    .map(UserDTO::new)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(userDTOs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching users: " + e.getMessage());
        }
    }

    // Change from @GetMapping("/{id}") to @GetMapping("find/{id}")
    @GetMapping("find/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            if (user != null) {
                return new ResponseEntity<>(new UserDTO(user), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching user: " + e.getMessage());
        }
    }

    // Change from @GetMapping("/email/{email}") to @GetMapping("find-by-email/{email}")
    @GetMapping("find-by-email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        try {
            User user = userService.getUserByEmail(email);
            if (user != null) {
                return new ResponseEntity<>(new UserDTO(user), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching user: " + e.getMessage());
        }
    }

    // Change from @PutMapping("/{id}") to @PutMapping("update/{id}")
    @PutMapping("update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User user) {
        try {
            User updatedUser = userService.updateUser(id, user);
            if (updatedUser != null) {
                return new ResponseEntity<>(new UserDTO(updatedUser), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating user: " + e.getMessage());
        }
    }

    // Change from @DeleteMapping("/{id}") to @DeleteMapping("delete/{id}")
    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            if (user != null) {
                userService.deleteUser(id);
                return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting user: " + e.getMessage());
        }
    }

    // Change from @PatchMapping("/{id}/status") to @PatchMapping("update-status/{id}")
    @PatchMapping("update-status/{id}")
    public ResponseEntity<?> updateUserStatus(@PathVariable Long id, @RequestBody Boolean isActive) {
        try {
            User user = userService.getUserById(id);
            if (user != null) {
                user.setIsActive(isActive);
                User updatedUser = userService.updateUser(id, user);
                return new ResponseEntity<>(new UserDTO(updatedUser), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating user status: " + e.getMessage());
        }
    }
}