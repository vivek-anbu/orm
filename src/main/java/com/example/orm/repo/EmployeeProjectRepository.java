package com.example.orm.repo;
import com.example.orm.model.EmployeeProject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject,Long> { List<EmployeeProject> findByProjectId(Long projectId); }
