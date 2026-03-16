package com.deloitte.its.project.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.its.project.dto.IssueResponseDTO;

@FeignClient(name = "issue-service")
public interface IssueFeignClient {

    @GetMapping("/api/issues/project/{projectId}")
    List<IssueResponseDTO> getIssuesByProject(@PathVariable Integer projectId);
}
