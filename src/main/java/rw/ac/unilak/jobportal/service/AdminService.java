package rw.ac.unilak.jobportal.service;


import rw.ac.unilak.jobportal.entity.Admin;
import java.util.List;

public interface AdminService {
    Admin createAdmin(Admin admin);
    Admin getAdminById(Long id);
    Admin getAdminByUserId(Long userId);
    List<Admin> getAllAdmins();
    Admin updateAdmin(Long id, Admin admin);
    void deleteAdmin(Long id);
    boolean existsByEmployeeId(String employeeId);
    List<Admin> getAdminsByRole(Admin.AdminRole role);
}
