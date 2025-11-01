package rw.ac.unilak.jobportal.repository;

import rw.ac.unilak.jobportal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByIsActiveTrue();
    List<Job> findByEmployerIdAndIsActiveTrue(Long employerId);
    List<Job> findByTitleContainingIgnoreCaseAndIsActiveTrue(String title);
    Boolean existsByTitleAndEmployerId(String title, Long employerId);
}
