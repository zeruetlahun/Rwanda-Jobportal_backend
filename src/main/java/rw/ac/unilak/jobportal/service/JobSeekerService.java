package rw.ac.unilak.jobportal.service;


import rw.ac.unilak.jobportal.entity.JobSeeker;
import java.util.List;

public interface JobSeekerService {
    JobSeeker createJobSeeker(JobSeeker jobSeeker);
    JobSeeker getJobSeekerById(Long id);
    JobSeeker getJobSeekerByUserId(Long userId);
    List<JobSeeker> getAllJobSeekers();
    JobSeeker updateJobSeeker(Long id, JobSeeker jobSeeker);
    void deleteJobSeeker(Long id);
}
