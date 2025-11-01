package rw.ac.unilak.jobportal.service;

import rw.ac.unilak.jobportal.entity.Application;
import java.util.List;
import java.util.Optional;

public interface ApplicationService {
    // CRUD Operations
    Application createApplication(Application application);
    Application getApplicationById(Long id);
    List<Application> getAllApplications();
    Application updateApplicationStatus(Long id, Application.ApplicationStatus status);
    void deleteApplication(Long id);

    // Query Operations
    List<Application> getApplicationsByJobSeeker(Long jobSeekerId);
    List<Application> getApplicationsByEmployer(Long employerId);
    List<Application> getApplicationsByJob(Long jobId);

    // Check operations
    boolean hasApplied(Long jobSeekerId, Long jobId);
    boolean existsByJobSeekerAndJob(Long jobSeekerId, Long jobId);
    Optional<Application> getByJobSeekerAndJob(Long jobSeekerId, Long jobId);

    // Statistics
    long countApplicationsByEmployer(Long employerId);
    long countPendingApplicationsByEmployer(Long employerId);
    long countAcceptedApplicationsByEmployer(Long employerId);

    // Additional methods for frontend API
    boolean checkDuplicateApplication(Long jobSeekerId, Long jobId);
}