package com.deloitte.its.project.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.its.project.dto.IssueResponseDTO;
import com.deloitte.its.project.dto.ProjectRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.dto.UserResponseDTO;
import com.deloitte.its.project.entity.Project;
import com.deloitte.its.project.exception.DuplicateProjectException;
import com.deloitte.its.project.exception.ProjectNotFoundException;
import com.deloitte.its.project.exception.UnauthorizedProjectCreationException;
import com.deloitte.its.project.feign.IssueFeignClient;
import com.deloitte.its.project.feign.UserFeignClient;
import com.deloitte.its.project.repository.ProjectRepo;
import com.deloitte.its.project.service.ProjectService;


/**
 * Service implementation for Project Service.
 * Handles project CRUD business logic and calls issue-service using Feign.
 */
@Service
public class ProjectServiceImpl implements ProjectService{

    @Autowired
    private ProjectRepo projectRepository;
    
    @Autowired
    private IssueFeignClient issueFeignClient;
    
    @Autowired
    private UserFeignClient userFeignClient;

    @Override
    public ProjectResponseDTO createProject(ProjectRequestDTO request)
    {
        // check if project already exists
        if(projectRepository.existsByProjectName(request.getProjectName()))
        {
            throw new DuplicateProjectException("Project already exists");
        }
        // call User Service using Feign
        UserResponseDTO user = userFeignClient.getUserById(request.getProjectOwner());
        // check role
        if(user.getRole().equalsIgnoreCase("ASSIGNEE"))
        {
            throw new UnauthorizedProjectCreationException("Assignee cannot create project");
        }
        // create project
        Project project = new Project();
        project.setProjectName(request.getProjectName());
        project.setProjectOwner(request.getProjectOwner());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());

        Project saved = projectRepository.save(project);

        ProjectResponseDTO dto = new ProjectResponseDTO();
        dto.setProjectId(saved.getProjectId());
        dto.setProjectName(saved.getProjectName());
        dto.setProjectOwner(saved.getProjectOwner());
        dto.setStartDate(saved.getStartDate());
        dto.setEndDate(saved.getEndDate());

        return dto;
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects()
    {
        List<Project> projects = projectRepository.findAll();
        List<ProjectResponseDTO> list = new ArrayList<>();
        for(Project p : projects)
        {
            ProjectResponseDTO dto = new ProjectResponseDTO();
            dto.setProjectId(p.getProjectId());
            dto.setProjectName(p.getProjectName());
            dto.setProjectOwner(p.getProjectOwner());
            dto.setStartDate(p.getStartDate());
            dto.setEndDate(p.getEndDate());
            list.add(dto);
        }
        return list;
    }
    
    @Override
    public ProjectResponseDTO getProjectById(Integer projectId) {
        Optional<Project> optional = projectRepository.findById(projectId);
        if(optional.isEmpty())
        {
            throw new ProjectNotFoundException("Project not found with id "+projectId);
        }

        Project p = optional.get();
        ProjectResponseDTO dto = new ProjectResponseDTO();
        dto.setProjectId(p.getProjectId());
        dto.setProjectName(p.getProjectName());
        dto.setProjectOwner(p.getProjectOwner());
        dto.setStartDate(p.getStartDate());
        dto.setEndDate(p.getEndDate());
        return dto;
    }

    @Override
    public void deleteProject(Integer projectId)
    {
        if(!projectRepository.existsById(projectId))
        {
            throw new ProjectNotFoundException("Project not found");
        }
        projectRepository.deleteById(projectId);
    }

    @Override
    public ProjectResponseDTO updateProject(Integer projectId, ProjectRequestDTO request)
    {
        Optional<Project> optional = projectRepository.findById(projectId);
        if(optional.isEmpty())
        {
            throw new ProjectNotFoundException("Project not found");
        }

        Project project = optional.get();
        project.setProjectName(request.getProjectName());
        project.setProjectOwner(request.getProjectOwner());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());

        projectRepository.save(project);
        ProjectResponseDTO dto = new ProjectResponseDTO();
        dto.setProjectId(project.getProjectId());
        dto.setProjectName(project.getProjectName());
        dto.setProjectOwner(project.getProjectOwner());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        return dto;
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByOwner(Integer ownerId)
    {
        List<Project> projects = projectRepository.findByProjectOwner(ownerId);
        
        if (projects.isEmpty()) {
            throw new ProjectNotFoundException("No projects are owned by that user id");
        }
        
        List<ProjectResponseDTO> list = new ArrayList<>();

        for(Project p : projects)
        {
            ProjectResponseDTO dto = new ProjectResponseDTO();
            dto.setProjectId(p.getProjectId());
            dto.setProjectName(p.getProjectName());
            dto.setProjectOwner(p.getProjectOwner());
            dto.setStartDate(p.getStartDate());
            dto.setEndDate(p.getEndDate());
            list.add(dto);
        }
        return list;
    }
    
    @Override
    public List<IssueResponseDTO> getIssuesByProjectId(Integer projectId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        List<IssueResponseDTO> issues = issueFeignClient.getIssuesByProject(projectId);
        if (issues.isEmpty()) {
            throw new ProjectNotFoundException("No issues found for project id: " + projectId);
        }
        return issues;
    }
    
    @Override
    public List<IssueResponseDTO> getIssuesByProjectName(String projectName) {
        Project project = projectRepository.findByProjectName(projectName)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        return issueFeignClient.getIssuesByProject(project.getProjectId());
    }
}