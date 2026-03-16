package com.deloitte.its.issue.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.its.issue.dto.ProjectResponseDTO;

@FeignClient(name = "project-service")
public interface ProjectFeignClient {

    @GetMapping("/api/projects/{projectId}")
    ProjectResponseDTO getProjectById(@PathVariable Integer projectId);

}