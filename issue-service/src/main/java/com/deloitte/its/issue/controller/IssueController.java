package com.deloitte.its.issue.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.its.issue.dto.IssueRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.service.IssueService;

import jakarta.validation.Valid;

@RestController
//It marks a class as a REST API controller and automatically serializes return values to JSON.
@RequestMapping("/api/issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @PostMapping
    public ResponseEntity<IssueResponseDTO> createIssue(@Valid @RequestBody IssueRequestDTO request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(issueService.createIssue(request));
    }

    @GetMapping
    public ResponseEntity<List<IssueResponseDTO>> getAllIssues()
    {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    @GetMapping("/{issueId}")
    public ResponseEntity<IssueResponseDTO> getIssueById(@PathVariable Integer issueId)
    {
        return ResponseEntity.ok(issueService.getIssueById(issueId));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProject(@PathVariable Integer projectId)
    {
        return ResponseEntity.ok(issueService.getIssuesByProject(projectId));
    }

    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByAssignee(@PathVariable Integer assigneeId)
    {
        return ResponseEntity.ok(issueService.getIssuesByAssignee(assigneeId));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByOwner(@PathVariable Integer ownerId)
    {
        return ResponseEntity.ok(issueService.getIssuesByOwner(ownerId));
    }

    @PutMapping("/{issueId}")
    public ResponseEntity<IssueResponseDTO> updateIssue(@PathVariable Integer issueId,@RequestBody IssueRequestDTO request)
    {
        return ResponseEntity.ok(issueService.updateIssue(issueId, request));
    }
}