package com.deloitte.its.issue.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="issues")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Issue {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;

    @NotBlank(message="Summary cannot be empty")
    @Column(nullable=false)
    private String summary;
    private String description;
    
    @Enumerated(EnumType.STRING)
    @NotNull(message="Priority is required")
    private IssuePriority priority;

    @Enumerated(EnumType.STRING)
    @NotNull(message="Status is required")
    private IssueStatus status;

    @Enumerated(EnumType.STRING)
    @NotNull(message="Issue type is required")
    private IssueType type;
    
    @NotNull(message="Project Id is required")
    private Integer projectId;

    @NotNull(message="Assignee Id is required")
    private Integer assigneeId;

    @Column(name = "created_by")
    private Integer createdBy;

    private LocalDate createdOn;
    private LocalDate lastUpdated;


}
