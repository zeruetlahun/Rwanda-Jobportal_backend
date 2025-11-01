package rw.ac.unilak.jobportal.service;

import rw.ac.unilak.jobportal.entity.Employer;
import java.util.List;

public interface EmployerService {
    Employer createEmployer(Employer employer);
    Employer getEmployerById(Long id);
    Employer getEmployerByUserId(Long userId);
    List<Employer> getAllEmployers();
    List<Employer> getVerifiedEmployers();
    Employer updateEmployer(Long id, Employer employer);
    void deleteEmployer(Long id);
    boolean existsByCompanyName(String companyName);
}
