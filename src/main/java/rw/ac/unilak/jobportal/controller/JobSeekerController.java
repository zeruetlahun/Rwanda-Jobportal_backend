package rw.ac.unilak.jobportal.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.jobportal.entity.JobSeeker;
import rw.ac.unilak.jobportal.service.JobSeekerService;

import java.util.List;

@CrossOrigin(origins = "https://rwanda-jobportal-webapp.vercel.app")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/job-seekers")
public class JobSeekerController {
    public final JobSeekerService jobSeekerService;

    @PostMapping("create")
    public ResponseEntity<?> createJobSeeker(@RequestBody JobSeeker jobSeeker) {
        try {
            jobSeeker.setId(null);
            JobSeeker newJobSeeker = jobSeekerService.createJobSeeker(jobSeeker);

            if (newJobSeeker != null && newJobSeeker.getId() != null) {
                return ResponseEntity.ok(newJobSeeker);
            } else {
                return ResponseEntity.badRequest().body("Failed to create job seeker");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating job seeker: " + e.getMessage());
        }
    }

    @GetMapping("find-all")
    public ResponseEntity<?> getAllJobSeekers() {
        try {
            List<JobSeeker> jobSeekers = jobSeekerService.getAllJobSeekers();
            return ResponseEntity.ok(jobSeekers);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching job seekers: " + e.getMessage());
        }
    }

    @GetMapping("find/{id}")
    public ResponseEntity<?> getJobSeekerById(@PathVariable Long id) {
        try {
            JobSeeker jobSeeker = jobSeekerService.getJobSeekerById(id);
            if (jobSeeker != null) {
                return new ResponseEntity<>(jobSeeker, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job seeker not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching job seeker: " + e.getMessage());
        }
    }

    @GetMapping("find-by-user/{userId}")
    public ResponseEntity<?> getJobSeekerByUserId(@PathVariable Long userId) {
        try {
            JobSeeker jobSeeker = jobSeekerService.getJobSeekerByUserId(userId);
            if (jobSeeker != null) {
                return new ResponseEntity<>(jobSeeker, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job seeker not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching job seeker: " + e.getMessage());
        }
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?> updateJobSeeker(@PathVariable Long id, @RequestBody JobSeeker jobSeeker) {
        try {
            JobSeeker updatedJobSeeker = jobSeekerService.updateJobSeeker(id, jobSeeker);
            if (updatedJobSeeker != null) {
                return new ResponseEntity<>(updatedJobSeeker, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job seeker not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating job seeker: " + e.getMessage());
        }
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteJobSeeker(@PathVariable Long id) {
        try {
            JobSeeker jobSeeker = jobSeekerService.getJobSeekerById(id);
            if (jobSeeker != null) {
                jobSeekerService.deleteJobSeeker(id);
                return new ResponseEntity<>("Job seeker deleted successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job seeker not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting job seeker: " + e.getMessage());
        }
    }
}