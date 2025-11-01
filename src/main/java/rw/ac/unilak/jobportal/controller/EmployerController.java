package rw.ac.unilak.jobportal.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.jobportal.entity.Employer;
import rw.ac.unilak.jobportal.service.EmployerService;

import java.util.List;

@CrossOrigin(origins = "https://rwanda-jobportal-webapp.vercel.app")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/employers")
public class EmployerController {
    public final EmployerService employerService;

    @PostMapping("create")
    public ResponseEntity<?> createEmployer(@RequestBody Employer employer) {
        try {
            employer.setId(null);
            Employer newEmployer = employerService.createEmployer(employer);

            if (newEmployer != null && newEmployer.getId() != null) {
                return ResponseEntity.ok(newEmployer);
            } else {
                return ResponseEntity.badRequest().body("Failed to create employer");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating employer: " + e.getMessage());
        }
    }

    @GetMapping("find-all")
    public ResponseEntity<?> getAllEmployers() {
        try {
            List<Employer> employers = employerService.getAllEmployers();
            return ResponseEntity.ok(employers);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching employers: " + e.getMessage());
        }
    }

    @GetMapping("find/{id}")
    public ResponseEntity<?> getEmployerById(@PathVariable Long id) {
        try {
            Employer employer = employerService.getEmployerById(id);
            if (employer != null) {
                return new ResponseEntity<>(employer, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Employer not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching employer: " + e.getMessage());
        }
    }

    @GetMapping("find-by-user/{userId}")
    public ResponseEntity<?> getEmployerByUserId(@PathVariable Long userId) {
        try {
            Employer employer = employerService.getEmployerByUserId(userId);
            if (employer != null) {
                return new ResponseEntity<>(employer, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Employer not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching employer: " + e.getMessage());
        }
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?> updateEmployer(@PathVariable Long id, @RequestBody Employer employer) {
        try {
            Employer updatedEmployer = employerService.updateEmployer(id, employer);
            if (updatedEmployer != null) {
                return new ResponseEntity<>(updatedEmployer, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Employer not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating employer: " + e.getMessage());
        }
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteEmployer(@PathVariable Long id) {
        try {
            Employer employer = employerService.getEmployerById(id);
            if (employer != null) {
                employerService.deleteEmployer(id);
                return new ResponseEntity<>("Employer deleted successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Employer not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting employer: " + e.getMessage());
        }
    }

    @PatchMapping("update-verification/{id}")
    public ResponseEntity<?> updateEmployerVerification(@PathVariable Long id, @RequestBody Boolean verified) {
        try {
            Employer employer = employerService.getEmployerById(id);
            if (employer != null) {
                employer.setVerified(verified);
                Employer updatedEmployer = employerService.updateEmployer(id, employer);
                return new ResponseEntity<>(updatedEmployer, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Employer not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating employer verification: " + e.getMessage());
        }
    }

    @GetMapping("find-verified")
    public ResponseEntity<?> getVerifiedEmployers() {
        try {
            List<Employer> employers = employerService.getVerifiedEmployers();
            return ResponseEntity.ok(employers);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching verified employers: " + e.getMessage());
        }
    }
}