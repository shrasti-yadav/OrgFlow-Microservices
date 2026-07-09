package com.orgflow.projectservice.service.impl;
import com.orgflow.projectservice.model.Project;
import com.orgflow.projectservice.repository.ProjectRepository;
import com.orgflow.projectservice.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    @Override public Project createProject(Project p) { return projectRepository.save(p); }
    @Override public Optional<Project> getProjectById(Long id) { return projectRepository.findById(id); }
    @Override public List<Project> getAllProjects() { return projectRepository.findAll(); }
    @Override public Project updateProject(Long id, Project d) {
        Project p = projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        p.setProjectName(d.getProjectName()); p.setRequiredSkills(d.getRequiredSkills());
        return projectRepository.save(p);
    }
    @Override public void deleteProject(Long id) { projectRepository.deleteById(id); }
    @Override public List<Project> getOpenProjects() { return projectRepository.findByProjectStatus("OPEN"); }

    @Override
    public Project assignEmployee(Long projectId, Long employeeId) {
        Project p = projectRepository.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found"));
        if (p.getAssignedEmployees() == null) {
            p.setAssignedEmployees(new java.util.ArrayList<>());
        }
        if (!p.getAssignedEmployees().contains(employeeId)) {
            p.getAssignedEmployees().add(employeeId);
        }
        return projectRepository.save(p);
    }
}
