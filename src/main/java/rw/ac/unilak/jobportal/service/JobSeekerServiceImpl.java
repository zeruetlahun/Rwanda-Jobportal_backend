
package rw.ac.unilak.jobportal.service;

import rw.ac.unilak.jobportal.entity.JobSeeker;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.unilak.jobportal.repository.JobSeekerRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class JobSeekerServiceImpl implements JobSeekerService {
    public final JobSeekerRepository jobSeekerRepository;

    @Override
    public JobSeeker createJobSeeker(JobSeeker jobSeeker) {
        return jobSeekerRepository.save(jobSeeker);
    }

    @Override
    public JobSeeker getJobSeekerById(Long id) {
        Optional<JobSeeker> jobSeeker = jobSeekerRepository.findById(id);
        return jobSeeker.orElse(null);
    }

    @Override
    public JobSeeker getJobSeekerByUserId(Long userId) {
        Optional<JobSeeker> jobSeeker = jobSeekerRepository.findByUserId(userId);
        return jobSeeker.orElse(null);
    }

    @Override
    public List<JobSeeker> getAllJobSeekers() {
        return jobSeekerRepository.findAll();
    }

    @Override
    public JobSeeker updateJobSeeker(Long id, JobSeeker jobSeekerDetails) {
        Optional<JobSeeker> optionalJobSeeker = jobSeekerRepository.findById(id);
        if (optionalJobSeeker.isPresent()) {
            JobSeeker jobSeeker = optionalJobSeeker.get();
            jobSeeker.setFullName(jobSeekerDetails.getFullName());
            jobSeeker.setPhone(jobSeekerDetails.getPhone());
            jobSeeker.setAddress(jobSeekerDetails.getAddress());
            jobSeeker.setSummary(jobSeekerDetails.getSummary());
            jobSeeker.setSkills(jobSeekerDetails.getSkills());
            return jobSeekerRepository.save(jobSeeker);
        }
        return null;
    }

    @Override
    public void deleteJobSeeker(Long id) {
        jobSeekerRepository.deleteById(id);
    }
}



