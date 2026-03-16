package com.deloitte.its.issue.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueResponseDTO {
	
	private Integer issueId;
    private String summary;
    private String description;
    private String priority;
    private String status;
    private String type;
    private Integer projectId;
    private Integer assigneeId;
    private Integer createdBy;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
}
