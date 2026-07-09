package com.orgflow.projectservice.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.*;

@Entity
@Table(name = "projects")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String projectName;
    @Column(length = 1000) private String description;
    @Column(nullable = false, length = 1000) private String requiredSkills;
    private String projectStatus;
    private BigDecimal budget;
    private LocalDate deadline;
    private Long managerId;

    @ElementCollection
    @CollectionTable(name = "project_assignments", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "employee_id")
    private List<Long> assignedEmployees = new ArrayList<>();
}
