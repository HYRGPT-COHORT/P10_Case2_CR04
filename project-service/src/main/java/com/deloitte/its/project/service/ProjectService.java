package com.deloitte.its.project.service;

import java.util.List;
import com.deloitte.its.project.dto.IssueResponseDTO;
import com.deloitte.its.project.dto.ProjectRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;

public interface ProjectService
{
	ProjectResponseDTO createProject(ProjectRequestDTO request);
	List<ProjectResponseDTO> getAllProjects();
	ProjectResponseDTO getProjectById(Integer projectId);	
	List<ProjectResponseDTO> getProjectsByOwner(Integer ownerId);
	ProjectResponseDTO updateProject(Integer projectId, ProjectRequestDTO request);	
	void deleteProject(Integer projectId);
	List<IssueResponseDTO> getIssuesByProjectId(Integer projectId);
	List<IssueResponseDTO> getIssuesByProjectName(String projectName);

}