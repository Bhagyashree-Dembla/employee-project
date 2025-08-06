package com.employees.employee_project.controller;

import com.employees.employee_project.entity.Employee;
import com.employees.employee_project.repository.ProjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectRepository projectRepository;

    public ProjectController(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @GetMapping("/{projectId}/employees")
    public ResponseEntity<List<Employee>> getEmployeesForProject(@PathVariable Integer projectId) {
        return projectRepository.findById(projectId)
                .map(project -> ResponseEntity.ok(project.getEmployees()))
                .orElse(ResponseEntity.notFound().build());
    }
}
