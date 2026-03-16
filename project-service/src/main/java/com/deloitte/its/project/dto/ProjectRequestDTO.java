package com.deloitte.its.project.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectRequestDTO 
{
	@NotBlank(message="Project name cannot be empty")
    private String projectName;

    @NotNull(message="Project owner required")
    private Integer projectOwner;

    private LocalDate startDate;
    private LocalDate endDate;
}