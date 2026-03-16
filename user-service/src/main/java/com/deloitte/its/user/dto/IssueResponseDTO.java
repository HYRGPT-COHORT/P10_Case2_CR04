package com.deloitte.its.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueResponseDTO 
{
	 private Integer issueId;
	 private String summary;
	 private String priority;
	 private String status;
	 private Integer projectId;
}
