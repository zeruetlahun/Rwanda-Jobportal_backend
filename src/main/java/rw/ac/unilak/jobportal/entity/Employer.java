package rw.ac.unilak.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employer extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String companyName;

    private String description;
    private String website;
    private String industry;
    private Boolean verified = false;
}
