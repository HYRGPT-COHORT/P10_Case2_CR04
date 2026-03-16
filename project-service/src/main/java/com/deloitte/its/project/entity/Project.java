package com.deloitte.its.project.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "projects")
@Data
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer projectId;

    @NotBlank(message="Project name cannot be empty")
    @Column(nullable=false)
    private String projectName;

    @NotNull(message="Project owner required")
    @Column(nullable=false)
    private Integer projectOwner;
    
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;
 
    @NotNull
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;
    //validation.constraints.FutureOrPresent;
}