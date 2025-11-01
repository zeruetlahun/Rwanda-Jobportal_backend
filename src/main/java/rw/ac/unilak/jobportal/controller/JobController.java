package rw.ac.unilak.jobportal.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.jobportal.dto.JobDTO;
import rw.ac.unilak.jobportal.entity.Job;
import rw.ac.unilak.jobportal.service.JobService;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "https://rwanda-jobportal-webapp.vercel.app")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/jobs")
public class JobController {
    public final JobService jobService;

    @PostMapping("create")
    public ResponseEntity<?> createJob(@RequestBody Job job) {
        try {
            job.setId(null);
            Job newJob = jobService.createJob(job);

            if (newJob != null && newJob.getId() != null) {
                return ResponseEntity.ok(new JobDTO(newJob));
            } else {
                return ResponseEntity.badRequest().body("Failed to create job");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating job: " + e.getMessage());
        }
    }

    @GetMapping("find-all")
    public ResponseEntity<?> getAllJobs() {
        try {
            List<Job> jobs = jobService.getAllJobs();
            List<JobDTO> jobDTOs = jobs.stream()
                    .map(JobDTO::new)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(jobDTOs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching jobs: " + e.getMessage());
        }
    }

    @GetMapping("find-active")
    public ResponseEntity<?> getActiveJobs() {
        try {
            List<Job> jobs = jobService.getActiveJobs();
            List<JobDTO> jobDTOs = jobs.stream()
                    .map(JobDTO::new)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(jobDTOs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching active jobs: " + e.getMessage());
        }
    }

    @GetMapping("find/{id}")
    public ResponseEntity<?> getJobById(@PathVariable Long id) {
        try {
            Job job = jobService.getJobById(id);
            if (job != null) {
                return new ResponseEntity<>(new JobDTO(job), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching job: " + e.getMessage());
        }
    }

    @GetMapping("search")
    public ResponseEntity<?> searchJobs(@RequestParam String keyword) {
        try {
            List<Job> jobs = jobService.searchJobs(keyword);
            List<JobDTO> jobDTOs = jobs.stream()
                    .map(JobDTO::new)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(jobDTOs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error searching jobs: " + e.getMessage());
        }
    }

    @GetMapping("find-by-employer/{employerId}")
    public ResponseEntity<?> getJobsByEmployer(@PathVariable Long employerId) {
        try {
            List<Job> jobs = jobService.getJobsByEmployer(employerId);
            List<JobDTO> jobDTOs = jobs.stream()
                    .map(JobDTO::new)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(jobDTOs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching employer jobs: " + e.getMessage());
        }
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?> updateJob(@PathVariable Long id, @RequestBody Job job) {
        try {
            Job updatedJob = jobService.updateJob(id, job);
            if (updatedJob != null) {
                return new ResponseEntity<>(new JobDTO(updatedJob), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating job: " + e.getMessage());
        }
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long id) {
        try {
            Job job = jobService.getJobById(id);
            if (job != null) {
                jobService.deleteJob(id);
                return new ResponseEntity<>("Job deleted successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting job: " + e.getMessage());
        }
    }

    @PatchMapping("update-status/{id}")
    public ResponseEntity<?> updateJobStatus(@PathVariable Long id, @RequestBody Boolean isActive) {
        try {
            Job job = jobService.getJobById(id);
            if (job != null) {
                job.setIsActive(isActive);
                Job updatedJob = jobService.updateJob(id, job);
                return new ResponseEntity<>(new JobDTO(updatedJob), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Job not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating job status: " + e.getMessage());
        }
    }
}