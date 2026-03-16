package com.deloitte.its.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectResponseDTO {
	
	private Integer projectId;
	private String projectName;
	private Integer projectOwner;

}
