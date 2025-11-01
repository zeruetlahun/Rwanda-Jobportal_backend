package rw.ac.unilak.jobportal.repository;

import rw.ac.unilak.jobportal.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByUserId(Long userId);
//    Optional<Admin> findByEmployeeId(String employeeId);
    Boolean existsByEmployeeId(String employeeId);
}
