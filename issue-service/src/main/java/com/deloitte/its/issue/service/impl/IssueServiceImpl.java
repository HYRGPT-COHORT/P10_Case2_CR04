package com.deloitte.its.issue.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.its.issue.dto.IssueRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.dto.ProjectResponseDTO;
import com.deloitte.its.issue.dto.UserResponseDTO;
import com.deloitte.its.issue.entity.Issue;
import com.deloitte.its.issue.entity.IssuePriority;
import com.deloitte.its.issue.entity.IssueStatus;
import com.deloitte.its.issue.entity.IssueType;
import com.deloitte.its.issue.exception.DuplicateIssueException;
import com.deloitte.its.issue.exception.IssueNotFoundException;
import com.deloitte.its.issue.exception.UnauthorizedIssueCreationException;
import com.deloitte.its.issue.feign.ProjectFeignClient;
import com.deloitte.its.issue.feign.UserFeignClient;
import com.deloitte.its.issue.repository.IssueRepository;
import com.deloitte.its.issue.service.IssueService;

@Service
public class IssueServiceImpl implements IssueService{

    @Autowired
    private IssueRepository issueRepository;
    
    @Autowired
    private UserFeignClient userFeignClient;
    
    @Autowired
    private ProjectFeignClient projectFeignClient;

    @Override
    public IssueResponseDTO createIssue(IssueRequestDTO request) {
    	
    	//assigne validation
    	if(request.getAssigneeId() == null || request.getAssigneeId() <= 0)
    	{
    	    throw new UnauthorizedIssueCreationException("Invalid assignee id");
    	}
    	//check issue creator role
    	UserResponseDTO user = userFeignClient.getUserById(request.getCreatedBy());

    	if(user.getRole().equalsIgnoreCase("ASSIGNEE"))
    	{
    	    throw new UnauthorizedIssueCreationException("Assignee cannot create issue");
    	}
    	
    	//check if the project exists or not 
    	ProjectResponseDTO project;
    	try{
    		project= projectFeignClient.getProjectById(request.getProjectId());
    	}
    	catch(Exception e)	
    	{
    	    throw new IssueNotFoundException("Project does not exist with id "+request.getProjectId());
    	}

        if(issueRepository.existsBySummaryAndProjectId(request.getSummary(),request.getProjectId())){
            throw new DuplicateIssueException("Issue with same summary already exists in this project");
        }

        Issue issue = new Issue();

        issue.setSummary(request.getSummary());
        issue.setDescription(request.getDescription());
        issue.setPriority(IssuePriority.valueOf(request.getPriority()));
        issue.setStatus(IssueStatus.valueOf(request.getStatus()));
        issue.setType(IssueType.valueOf(request.getType()));
        issue.setProjectId(request.getProjectId());
        issue.setAssigneeId(request.getAssigneeId());
        issue.setCreatedBy(request.getCreatedBy());
        issue.setCreatedOn(request.getCreatedOn());
        issue.setLastUpdated(request.getLastUpdated());

        Issue saved = issueRepository.save(issue);
        return mapToDTO(saved);
    }

    @Override
    public List<IssueResponseDTO> getAllIssues() {

        List<IssueResponseDTO> list = new ArrayList<>();

        for(Issue issue : issueRepository.findAll()){
            list.add(mapToDTO(issue));
        }

        return list;
    }

    @Override
    public IssueResponseDTO getIssueById(Integer issueId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found"));
        return mapToDTO(issue);
    }

    @Override
    public List<IssueResponseDTO> getIssuesByProject(Integer projectId) {
        List<Issue> issues = issueRepository.findByProjectId(projectId);
        if (issues.isEmpty()) {
            throw new IssueNotFoundException("No issues found for project id: " + projectId);
        }

        List<IssueResponseDTO> list = new ArrayList<>();

        for(Issue issue : issues){
            list.add(mapToDTO(issue));
        }
        return list;
    }

    @Override
    public List<IssueResponseDTO> getIssuesByAssignee(Integer assigneeId) {
        List<IssueResponseDTO> list = new ArrayList<>();

        for(Issue issue : issueRepository.findByAssigneeId(assigneeId)){
            list.add(mapToDTO(issue));
        }
        return list;
    }

    @Override
    public List<IssueResponseDTO> getIssuesByOwner(Integer ownerId) {
        List<Issue> issues = issueRepository.findByCreatedBy(ownerId);
        if (issues.isEmpty()) {
            throw new IssueNotFoundException("No issues found for owner id: " + ownerId);
        }

        List<IssueResponseDTO> list = new ArrayList<>();

        for (Issue issue : issues) {
            list.add(mapToDTO(issue));
        }

        return list;
    }

    @Override
    public IssueResponseDTO updateIssue(Integer issueId, IssueRequestDTO request) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found"));

        issue.setSummary(request.getSummary());
        issue.setDescription(request.getDescription());
        issue.setPriority(IssuePriority.valueOf(request.getPriority()));
        issue.setStatus(IssueStatus.valueOf(request.getStatus()));
        issue.setType(IssueType.valueOf(request.getType()));
        issue.setProjectId(request.getProjectId());
        issue.setAssigneeId(request.getAssigneeId());
        issue.setCreatedBy(request.getCreatedBy());
        issue.setLastUpdated(request.getLastUpdated());

        Issue updated = issueRepository.save(issue);

        return mapToDTO(updated);
    }

    private IssueResponseDTO mapToDTO(Issue issue){

        IssueResponseDTO dto = new IssueResponseDTO();

        dto.setIssueId(issue.getIssueId());
        dto.setSummary(issue.getSummary());
        dto.setDescription(issue.getDescription());
        dto.setPriority(issue.getPriority().name());
        dto.setStatus(issue.getStatus().name());
        dto.setType(issue.getType().name());
        dto.setProjectId(issue.getProjectId());
        dto.setAssigneeId(issue.getAssigneeId());
        dto.setCreatedBy(issue.getCreatedBy());
        dto.setCreatedOn(issue.getCreatedOn());
        dto.setLastUpdated(issue.getLastUpdated());

        return dto;
    }
}