package com.orgflow.employeeservice.model;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;

@Entity
@Table(name = "employees")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String firstName;
    @Column(nullable = false) private String lastName;
    @Column(nullable = false, unique = true) private String email;
    private String phoneNumber;
    private String department;
    private String designation;
    @Column(length = 1000) private String skills;
    @ManyToOne @JoinColumn(name = "manager_id") private Employee manager;
    @OneToMany(mappedBy = "manager", cascade = CascadeType.ALL) private List<Employee> subordinates;
    private LocalDate joiningDate;
    private BigDecimal salary;
}
