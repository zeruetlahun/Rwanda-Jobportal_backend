package rw.ac.unilak.jobportal.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.unilak.jobportal.entity.Employer;
import rw.ac.unilak.jobportal.repository.EmployerRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EmployerServiceImpl implements EmployerService {
    public final EmployerRepository employerRepository;

    @Override
    public Employer createEmployer(Employer employer) {
        return employerRepository.save(employer);
    }

    @Override
    public Employer getEmployerById(Long id) {
        Optional<Employer> employer = employerRepository.findById(id);
        return employer.orElse(null);
    }

    @Override
    public Employer getEmployerByUserId(Long userId) {
        Optional<Employer> employer = employerRepository.findByUserId(userId);
        return employer.orElse(null);
    }

    @Override
    public List<Employer> getAllEmployers() {
        return employerRepository.findAll();
    }

    @Override
    public List<Employer> getVerifiedEmployers() {
        return employerRepository.findAll().stream()
                .filter(Employer::getVerified)
                .toList();
    }

    @Override
    public Employer updateEmployer(Long id, Employer employerDetails) {
        Optional<Employer> optionalEmployer = employerRepository.findById(id);
        if (optionalEmployer.isPresent()) {
            Employer employer = optionalEmployer.get();
            employer.setCompanyName(employerDetails.getCompanyName());
            employer.setDescription(employerDetails.getDescription());
            employer.setWebsite(employerDetails.getWebsite());
            employer.setIndustry(employerDetails.getIndustry());
            employer.setVerified(employerDetails.getVerified());
            return employerRepository.save(employer);
        }
        return null;
    }

    @Override
    public void deleteEmployer(Long id) {
        employerRepository.deleteById(id);
    }

    @Override
    public boolean existsByCompanyName(String companyName) {
        return employerRepository.existsByCompanyName(companyName);
    }
}

