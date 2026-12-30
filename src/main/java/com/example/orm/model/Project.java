package com.example.orm.model;

import jakarta.persistence.*;

import java.util.*;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Embedded
    private ProjectLocation location;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EmployeeProject> assignments = new ArrayList<>();

    protected Project() {
    }

    public Project(String name, ProjectLocation location, ProjectStatus status) {
        this.name = name;
        this.location = location;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ProjectLocation getLocation() {
        return location;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public List<EmployeeProject> getAssignments() {
        return assignments;
    }
}
