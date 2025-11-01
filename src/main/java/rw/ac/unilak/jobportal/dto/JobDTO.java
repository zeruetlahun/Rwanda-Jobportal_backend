package rw.ac.unilak.jobportal.dto;

import lombok.Data;
import rw.ac.unilak.jobportal.entity.Job;

import java.time.LocalDateTime;

@Data
public class JobDTO {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String jobType;
    private String salaryRange;
    private String requirements;
    private String companyName;
    private LocalDateTime createdAt;

    public JobDTO(Job job) {
        this.id = job.getId();
        this.title = job.getTitle();
        this.description = job.getDescription();
        this.location = job.getLocation();
        this.jobType = job.getJobType();
        this.salaryRange = job.getSalaryRange();
        this.requirements = job.getRequirements();
        this.companyName = job.getEmployer().getCompanyName();
        this.createdAt = job.getCreatedAt();
    }
}
