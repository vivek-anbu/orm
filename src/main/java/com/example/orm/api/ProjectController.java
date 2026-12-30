package com.example.orm.api;

import com.example.orm.repo.ProjectRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectRepository projects;

    public ProjectController(ProjectRepository projects) {
        this.projects = projects;
    }

    @GetMapping
    public List<Map<String, Object>> all() {
        return projects.findAll().stream().map(p -> Map.<String, Object>of("id", p.getId(), "name", p.getName(), "status", p.getStatus(), "city", p.getLocation().getCity(), "assignmentCount", p.getAssignments().size())).toList();
    }
}
