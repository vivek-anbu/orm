package com.example.orm.repo;
import com.example.orm.model.EmployeeProfile;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeProfileRepository extends JpaRepository<EmployeeProfile,Long> {}
