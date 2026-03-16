package com.deloitte.its.user.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.its.user.dto.IssueResponseDTO;

@FeignClient(name = "issue-service")
public interface IssueFeignClient {

    @GetMapping("/api/issues/assignee/{assigneeId}")
    List<IssueResponseDTO> getIssuesByAssignee(@PathVariable Integer assigneeId);

}