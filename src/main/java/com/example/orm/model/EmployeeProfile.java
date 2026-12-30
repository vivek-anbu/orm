package com.example.orm.model;

import jakarta.persistence.*;

@Entity
@Table(name = "employee_profiles")
public class EmployeeProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phoneNumber;
    private String officeLocation;
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false, unique = true)
    private Employee employee;

    protected EmployeeProfile() {
    }

    public EmployeeProfile(Employee employee, String phoneNumber, String officeLocation) {
        this.employee = employee;
        this.phoneNumber = phoneNumber;
        this.officeLocation = officeLocation;
    }

    public Long getId() {
        return id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getOfficeLocation() {
        return officeLocation;
    }
}
