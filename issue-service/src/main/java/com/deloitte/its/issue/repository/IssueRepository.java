package com.deloitte.its.issue.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.deloitte.its.issue.entity.Issue;

public interface IssueRepository  extends JpaRepository<Issue, Integer>{
	
	List<Issue> findByProjectId(Integer projectId);

    List<Issue> findByProjectIdIn(List<Integer> projectIds);

    List<Issue> findByAssigneeId(Integer assigneeId);

    List<Issue> findByCreatedBy(Integer ownerId);

    boolean existsBySummaryAndProjectId(String summary,Integer projectId);

}
