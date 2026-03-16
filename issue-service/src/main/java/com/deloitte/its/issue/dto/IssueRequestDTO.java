package com.deloitte.its.issue.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueRequestDTO
{
	@NotBlank(message="Summary cannot be empty")
    private String summary;

    private String description;

    @NotBlank
    private String priority;

    @NotBlank
    private String status;

    @NotBlank
    private String type;

    @NotNull
    private Integer projectId;

    @NotNull
    private Integer assigneeId;

    @NotNull(message = "Created by user id is required")
    private Integer createdBy;

    private LocalDate createdOn;
    private LocalDate lastUpdated;
}
