package rw.ac.unilak.jobportal.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.jobportal.entity.Application;
import rw.ac.unilak.jobportal.service.ApplicationService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "https://rwanda-jobportal-webapp.vercel.app")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    public final ApplicationService applicationService;

    @PostMapping("create")
    public ResponseEntity<?> createApplication(@RequestBody Application application) {
        try {
            // Validate required fields
            if (application.getJobSeeker() == null || application.getJobSeeker().getId() == null) {
                return ResponseEntity.badRequest().body("Job seeker information is required");
            }

            if (application.getJob() == null || application.getJob().getId() == null) {
                return ResponseEntity.badRequest().body("Job information is required");
            }

            Application newApplication = applicationService.createApplication(application);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Application submitted successfully");
            response.put("data", newApplication);
            response.put("applicationId", newApplication.getId());
            response.put("jobSeekerId", application.getJobSeeker().getId());
            response.put("jobId", application.getJob().getId());
            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            if (e.getMessage().contains("already applied")) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("message", "You have already applied for this job");
                errorResponse.put("duplicate", true);
                return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
            }
            return ResponseEntity.badRequest().body("Error creating application: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating application: " + e.getMessage());
        }
    }

    @GetMapping("find-all")
    public ResponseEntity<?> getAllApplications() {
        try {
            List<Application> applications = applicationService.getAllApplications();
            Map<String, Object> response = new HashMap<>();
            response.put("count", applications.size());
            response.put("data", applications);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching applications: " + e.getMessage());
        }
    }

    @GetMapping("find/{id}")
    public ResponseEntity<?> getApplicationById(@PathVariable Long id) {
        try {
            Application application = applicationService.getApplicationById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("data", application);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Application not found with id: " + id);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching application: " + e.getMessage());
        }
    }

    @GetMapping("find-by-jobseeker/{jobSeekerId}")
    public ResponseEntity<?> getApplicationsByJobSeeker(@PathVariable Long jobSeekerId) {
        try {
            List<Application> applications = applicationService.getApplicationsByJobSeeker(jobSeekerId);
            Map<String, Object> response = new HashMap<>();
            response.put("jobSeekerId", jobSeekerId);
            response.put("count", applications.size());
            response.put("data", applications);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching applications: " + e.getMessage());
        }
    }

    @GetMapping("find-by-employer/{employerId}")
    public ResponseEntity<?> getApplicationsByEmployer(@PathVariable Long employerId) {
        try {
            List<Application> applications = applicationService.getApplicationsByEmployer(employerId);
            Map<String, Object> response = new HashMap<>();
            response.put("employerId", employerId);
            response.put("count", applications.size());
            response.put("data", applications);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching applications: " + e.getMessage());
        }
    }

    @GetMapping("find-by-job/{jobId}")
    public ResponseEntity<?> getApplicationsByJob(@PathVariable Long jobId) {
        try {
            List<Application> applications = applicationService.getApplicationsByJob(jobId);
            Map<String, Object> response = new HashMap<>();
            response.put("jobId", jobId);
            response.put("count", applications.size());
            response.put("data", applications);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching applications: " + e.getMessage());
        }
    }

    @GetMapping("check-duplicate")
    public ResponseEntity<?> checkDuplicateApplication(
            @RequestParam Long jobSeekerId,
            @RequestParam Long jobId) {
        try {
            boolean isDuplicate = applicationService.checkDuplicateApplication(jobSeekerId, jobId);
            Map<String, Object> response = new HashMap<>();
            response.put("jobSeekerId", jobSeekerId);
            response.put("jobId", jobId);
            response.put("isDuplicate", isDuplicate);
            response.put("message", isDuplicate ? "Application already exists" : "No duplicate found");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error checking duplicate application: " + e.getMessage());
        }
    }

    @GetMapping("find-by-jobseeker-and-job")
    public ResponseEntity<?> getApplicationByJobSeekerAndJob(
            @RequestParam Long jobSeekerId,
            @RequestParam Long jobId) {
        try {
            Optional<Application> application = applicationService.getByJobSeekerAndJob(jobSeekerId, jobId);
            Map<String, Object> response = new HashMap<>();
            response.put("jobSeekerId", jobSeekerId);
            response.put("jobId", jobId);
            response.put("exists", application.isPresent());
            application.ifPresent(value -> response.put("data", value));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching application: " + e.getMessage());
        }
    }

    @PutMapping("update-status/{id}")
    public ResponseEntity<?> updateApplicationStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> statusRequest) {
        try {
            String statusStr = statusRequest.get("status");
            Application.ApplicationStatus status = Application.ApplicationStatus.valueOf(statusStr.toUpperCase());

            Application updatedApplication = applicationService.updateApplicationStatus(id, status);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Application status updated successfully");
            response.put("data", updatedApplication);
            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Application not found with id: " + id);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating application status: " + e.getMessage());
        }
    }

    @GetMapping("check-application")
    public ResponseEntity<?> checkApplication(
            @RequestParam Long jobSeekerId,
            @RequestParam Long jobId) {
        try {
            boolean hasApplied = applicationService.hasApplied(jobSeekerId, jobId);
            Map<String, Object> response = new HashMap<>();
            response.put("jobSeekerId", jobSeekerId);
            response.put("jobId", jobId);
            response.put("hasApplied", hasApplied);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error checking application: " + e.getMessage());
        }
    }

    @GetMapping("employer-stats/{employerId}")
    public ResponseEntity<?> getEmployerApplicationStats(@PathVariable Long employerId) {
        try {
            long totalApplications = applicationService.countApplicationsByEmployer(employerId);
            long pendingApplications = applicationService.countPendingApplicationsByEmployer(employerId);
            long acceptedApplications = applicationService.countAcceptedApplicationsByEmployer(employerId);

            Map<String, Object> response = new HashMap<>();
            response.put("employerId", employerId);
            response.put("totalApplications", totalApplications);
            response.put("pendingApplications", pendingApplications);
            response.put("acceptedApplications", acceptedApplications);
            response.put("rejectedApplications", totalApplications - pendingApplications - acceptedApplications);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching employer stats: " + e.getMessage());
        }
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteApplication(@PathVariable Long id) {
        try {
            applicationService.deleteApplication(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Application deleted successfully");
            response.put("deletedId", id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Application not found with id: " + id);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting application: " + e.getMessage());
        }
    }
}