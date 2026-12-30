package com.example.orm.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employee_projects", uniqueConstraints = @UniqueConstraint(columnNames = {"employee_id", "project_id"}))
public class EmployeeProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectRole role;
    private LocalDate assignedOn;
    @Column(precision = 8, scale = 2)
    private BigDecimal weeklyHours;

    protected EmployeeProject() {
    }

    public EmployeeProject(Employee employee, Project project, ProjectRole role, LocalDate assignedOn, BigDecimal weeklyHours) {
        this.employee = employee;
        this.project = project;
        this.role = role;
        this.assignedOn = assignedOn;
        this.weeklyHours = weeklyHours;
    }

    public Long getId() {
        return id;
    }

    public Employee getEmployee() {
        return employee;
    }

    public Project getProject() {
        return project;
    }

    public ProjectRole getRole() {
        return role;
    }

    public LocalDate getAssignedOn() {
        return assignedOn;
    }

    public BigDecimal getWeeklyHours() {
        return weeklyHours;
    }
}
