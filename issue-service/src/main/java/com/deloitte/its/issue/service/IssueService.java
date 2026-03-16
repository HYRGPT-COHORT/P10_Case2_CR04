package com.deloitte.its.issue.service;

import java.util.List;
import com.deloitte.its.issue.dto.IssueRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;

public interface IssueService {
	
	IssueResponseDTO createIssue(IssueRequestDTO request);
    List<IssueResponseDTO> getAllIssues();
    IssueResponseDTO getIssueById(Integer issueId);
    List<IssueResponseDTO> getIssuesByProject(Integer projectId);
    List<IssueResponseDTO> getIssuesByAssignee(Integer assigneeId);
    List<IssueResponseDTO> getIssuesByOwner(Integer ownerId);
    IssueResponseDTO updateIssue(Integer issueId, IssueRequestDTO request);
}
