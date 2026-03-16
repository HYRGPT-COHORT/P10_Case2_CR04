package com.deloitte.its.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.its.project.dto.IssueResponseDTO;
import com.deloitte.its.project.dto.ProjectRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.service.ProjectService;

import jakarta.validation.Valid;

/**
 * REST controller for Project Service.
 * Handles project CRUD and issue lookup by project.
 */

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(@Valid @RequestBody ProjectRequestDTO request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects()
    {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> getProjectById(@PathVariable Integer projectId)
    {
        return ResponseEntity.ok(projectService.getProjectById(projectId));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByOwner(@PathVariable Integer ownerId)
    {
        return ResponseEntity.ok(projectService.getProjectsByOwner(ownerId));
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> updateProject(@PathVariable Integer projectId,@RequestBody ProjectRequestDTO request)
    {
        return ResponseEntity.ok(projectService.updateProject(projectId, request));
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<String> deleteProject(@PathVariable Integer projectId)
    {
        projectService.deleteProject(projectId);
        return ResponseEntity.ok("Project deleted successfully");
    }
    
    @GetMapping("/{projectId}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectId(@PathVariable Integer projectId)
    {
        return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
    }
    
    @GetMapping("/projectName/{projectName}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectName(@PathVariable String projectName)
    {
        return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
    }
}