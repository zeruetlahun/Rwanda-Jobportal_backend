package rw.ac.unilak.jobportal.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.jobportal.entity.Admin;
import rw.ac.unilak.jobportal.service.AdminService;

import java.util.List;

@CrossOrigin(origins = "https://rwanda-jobportal-webapp.vercel.app")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/admins")
public class AdminController {
    public final AdminService adminService;

    @PostMapping("create")
    public ResponseEntity<?> createAdmin(@RequestBody Admin admin) {
        try {
            // Check if employee ID already exists
            if (admin.getEmployeeId() != null && adminService.existsByEmployeeId(admin.getEmployeeId())) {
                return ResponseEntity.badRequest().body("Admin with this employee ID already exists");
            }

            admin.setId(null);
            Admin newAdmin = adminService.createAdmin(admin);

            if (newAdmin != null && newAdmin.getId() != null) {
                return ResponseEntity.ok(newAdmin);
            } else {
                return ResponseEntity.badRequest().body("Failed to create admin");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating admin: " + e.getMessage());
        }
    }

    @GetMapping("find-all")
    public ResponseEntity<?> getAllAdmins() {
        try {
            List<Admin> admins = adminService.getAllAdmins();
            return ResponseEntity.ok(admins);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching admins: " + e.getMessage());
        }
    }

    @GetMapping("find/{id}")
    public ResponseEntity<?> getAdminById(@PathVariable Long id) {
        try {
            Admin admin = adminService.getAdminById(id);
            if (admin != null) {
                return new ResponseEntity<>(admin, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Admin not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching admin: " + e.getMessage());
        }
    }

    @GetMapping("find-by-user/{userId}")
    public ResponseEntity<?> getAdminByUserId(@PathVariable Long userId) {
        try {
            Admin admin = adminService.getAdminByUserId(userId);
            if (admin != null) {
                return new ResponseEntity<>(admin, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Admin not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching admin: " + e.getMessage());
        }
    }

    @GetMapping("find-by-role/{role}")
    public ResponseEntity<?> getAdminsByRole(@PathVariable Admin.AdminRole role) {
        try {
            List<Admin> admins = adminService.getAdminsByRole(role);
            return ResponseEntity.ok(admins);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching admins by role: " + e.getMessage());
        }
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?> updateAdmin(@PathVariable Long id, @RequestBody Admin admin) {
        try {
            Admin updatedAdmin = adminService.updateAdmin(id, admin);
            if (updatedAdmin != null) {
                return new ResponseEntity<>(updatedAdmin, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Admin not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating admin: " + e.getMessage());
        }
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteAdmin(@PathVariable Long id) {
        try {
            Admin admin = adminService.getAdminById(id);
            if (admin != null) {
                adminService.deleteAdmin(id);
                return new ResponseEntity<>("Admin deleted successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Admin not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting admin: " + e.getMessage());
        }
    }
}
