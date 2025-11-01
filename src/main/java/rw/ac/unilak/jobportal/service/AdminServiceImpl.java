package rw.ac.unilak.jobportal.service;

import rw.ac.unilak.jobportal.entity.Admin;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.unilak.jobportal.repository.AdminRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AdminServiceImpl implements AdminService {
    public final AdminRepository adminRepository;

    @Override
    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    @Override
    public Admin getAdminById(Long id) {
        Optional<Admin> admin = adminRepository.findById(id);
        return admin.orElse(null);
    }

    @Override
    public Admin getAdminByUserId(Long userId) {
        Optional<Admin> admin = adminRepository.findByUserId(userId);
        return admin.orElse(null);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public Admin updateAdmin(Long id, Admin adminDetails) {
        Optional<Admin> optionalAdmin = adminRepository.findById(id);
        if (optionalAdmin.isPresent()) {
            Admin admin = optionalAdmin.get();
            admin.setFirstName(adminDetails.getFirstName());
            admin.setLastName(adminDetails.getLastName());
            admin.setDepartment(adminDetails.getDepartment());
            admin.setPhone(adminDetails.getPhone());
            admin.setEmployeeId(adminDetails.getEmployeeId());
            admin.setRole(adminDetails.getRole());
            return adminRepository.save(admin);
        }
        return null;
    }

    @Override
    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmployeeId(String employeeId) {
        return adminRepository.existsByEmployeeId(employeeId);
    }

    @Override
    public List<Admin> getAdminsByRole(Admin.AdminRole role) {
        return adminRepository.findAll().stream()
                .filter(admin -> admin.getRole() == role)
                .toList();
    }
}