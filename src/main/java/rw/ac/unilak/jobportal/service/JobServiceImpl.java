package rw.ac.unilak.jobportal.service;

import rw.ac.unilak.jobportal.entity.Job;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.unilak.jobportal.entity.Job;
import rw.ac.unilak.jobportal.repository.JobRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class JobServiceImpl implements JobService {
    public final JobRepository jobRepository;

    @Override
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    @Override
    public Job getJobById(Long id) {
        Optional<Job> job = jobRepository.findById(id);
        return job.orElse(null);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public List<Job> getActiveJobs() {
        return jobRepository.findByIsActiveTrue();
    }

    @Override
    public List<Job> getJobsByEmployer(Long employerId) {
        return jobRepository.findByEmployerIdAndIsActiveTrue(employerId);
    }

    @Override
    public List<Job> searchJobs(String keyword) {
        return jobRepository.findByTitleContainingIgnoreCaseAndIsActiveTrue(keyword);
    }

    @Override
    public Job updateJob(Long id, Job jobDetails) {
        Optional<Job> optionalJob = jobRepository.findById(id);
        if (optionalJob.isPresent()) {
            Job job = optionalJob.get();
            job.setTitle(jobDetails.getTitle());
            job.setDescription(jobDetails.getDescription());
            job.setLocation(jobDetails.getLocation());
            job.setJobType(jobDetails.getJobType());
            job.setSalaryRange(jobDetails.getSalaryRange());
            job.setRequirements(jobDetails.getRequirements());
            job.setIsActive(jobDetails.getIsActive());
            return jobRepository.save(job);
        }
        return null;
    }

    @Override
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }

    @Override
    public boolean existsByTitleAndEmployer(String title, Long employerId) {
        return jobRepository.existsByTitleAndEmployerId(title, employerId);
    }
}