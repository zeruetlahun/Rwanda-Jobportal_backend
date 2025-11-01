package rw.ac.unilak.jobportal.service;

import rw.ac.unilak.jobportal.entity.Job;
import java.util.List;

public interface JobService {
    Job createJob(Job job);
    Job getJobById(Long id);
    List<Job> getAllJobs();
    List<Job> getActiveJobs();
    List<Job> getJobsByEmployer(Long employerId);
    List<Job> searchJobs(String keyword);
    Job updateJob(Long id, Job job);
    void deleteJob(Long id);
    boolean existsByTitleAndEmployer(String title, Long employerId);
}
