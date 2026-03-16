package com.deloitte.its.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.deloitte.its.project.entity.Project;

public interface ProjectRepo extends JpaRepository<Project,Integer>
{
    List<Project> findByProjectOwner(Integer ownerId);
    Optional<Project> findByProjectName(String projectname);
    boolean existsByProjectName(String projectName);
}