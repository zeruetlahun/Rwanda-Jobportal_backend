package rw.ac.unilak.jobportal.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.unilak.jobportal.entity.Application;
import rw.ac.unilak.jobportal.repository.ApplicationRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    public final ApplicationRepository applicationRepository;

    @Override
    public Application createApplication(Application application) {
        // Check for duplicate application
        if (hasApplied(application.getJobSeeker().getId(), application.getJob().getId())) {
            throw new RuntimeException("You have already applied for this job");
        }

        // Validate required fields
        if (application.getJobSeeker() == null || application.getJobSeeker().getId() == null) {
            throw new RuntimeException("Job seeker is required");
        }

        if (application.getJob() == null || application.getJob().getId() == null) {
            throw new RuntimeException("Job is required");
        }

        // Set default status if not provided
        if (application.getStatus() == null) {
            application.setStatus(Application.ApplicationStatus.PENDING);
        }

        return applicationRepository.save(application);
    }

    @Override
    public Application getApplicationById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + id));
    }

    @Override
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    @Override
    public Application updateApplicationStatus(Long id, Application.ApplicationStatus status) {
        Application application = getApplicationById(id);
        application.setStatus(status);
        return applicationRepository.save(application);
    }

    @Override
    public void deleteApplication(Long id) {
        if (!applicationRepository.existsById(id)) {
            throw new RuntimeException("Application not found with id: " + id);
        }
        applicationRepository.deleteById(id);
    }

    @Override
    public List<Application> getApplicationsByJobSeeker(Long jobSeekerId) {
        return applicationRepository.findByJobSeekerId(jobSeekerId);
    }

    @Override
    public List<Application> getApplicationsByEmployer(Long employerId) {
        return applicationRepository.findByJobEmployerId(employerId);
    }

    @Override
    public List<Application> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    @Override
    public boolean hasApplied(Long jobSeekerId, Long jobId) {
        return applicationRepository.existsByJobSeekerIdAndJobId(jobSeekerId, jobId);
    }

    @Override
    public boolean existsByJobSeekerAndJob(Long jobSeekerId, Long jobId) {
        return applicationRepository.existsByJobSeekerIdAndJobId(jobSeekerId, jobId);
    }

    @Override
    public Optional<Application> getByJobSeekerAndJob(Long jobSeekerId, Long jobId) {
        return applicationRepository.findByJobSeekerIdAndJobId(jobSeekerId, jobId);
    }

    @Override
    public long countApplicationsByEmployer(Long employerId) {
        return applicationRepository.countByJobEmployerId(employerId);
    }

    @Override
    public long countPendingApplicationsByEmployer(Long employerId) {
        return applicationRepository.countByJobEmployerIdAndStatus(employerId, Application.ApplicationStatus.PENDING);
    }

    @Override
    public long countAcceptedApplicationsByEmployer(Long employerId) {
        return applicationRepository.countByJobEmployerIdAndStatus(employerId, Application.ApplicationStatus.ACCEPTED);
    }

    @Override
    public boolean checkDuplicateApplication(Long jobSeekerId, Long jobId) {
        return applicationRepository.existsByJobSeekerIdAndJobId(jobSeekerId, jobId);
    }
}