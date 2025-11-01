package rw.ac.unilak.jobportal.repository;

import rw.ac.unilak.jobportal.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // Basic queries
    List<Application> findByJobSeekerId(Long jobSeekerId);
    List<Application> findByJobId(Long jobId);
    Optional<Application> findByJobSeekerIdAndJobId(Long jobSeekerId, Long jobId);
    boolean existsByJobSeekerIdAndJobId(Long jobSeekerId, Long jobId);

    // Employer-specific queries
    @Query("SELECT a FROM Application a WHERE a.job.employer.id = :employerId")
    List<Application> findByJobEmployerId(@Param("employerId") Long employerId);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.job.employer.id = :employerId")
    long countByJobEmployerId(@Param("employerId") Long employerId);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.job.employer.id = :employerId AND a.status = :status")
    long countByJobEmployerIdAndStatus(@Param("employerId") Long employerId, @Param("status") Application.ApplicationStatus status);

    // Additional query for specific application check
    @Query("SELECT a FROM Application a WHERE a.jobSeeker.id = :jobSeekerId AND a.job.id = :jobId")
    Optional<Application> findApplicationByJobSeekerAndJob(@Param("jobSeekerId") Long jobSeekerId, @Param("jobId") Long jobId);
}