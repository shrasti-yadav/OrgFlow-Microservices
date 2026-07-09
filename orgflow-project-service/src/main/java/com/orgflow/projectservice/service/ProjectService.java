package com.orgflow.projectservice.service;

import com.orgflow.projectservice.model.Project;
import java.util.List;
import java.util.Optional;

public interface ProjectService {
    Project createProject(Project p);
    Optional<Project> getProjectById(Long id);
    List<Project> getAllProjects();
    Project updateProject(Long id, Project d);
    void deleteProject(Long id);
    List<Project> getOpenProjects();
    Project assignEmployee(Long projectId, Long employeeId);
}
