package com.nicodev.gitcv.application.service;

import java.util.List;
import java.util.UUID;

import com.nicodev.gitcv.application.command.CreateProjectCommand;
import com.nicodev.gitcv.application.port.in.ProjectUseCase;
import com.nicodev.gitcv.application.port.out.ProjectRepository;
import com.nicodev.gitcv.domain.model.Project;

public class ProjectService implements ProjectUseCase {

  private final ProjectRepository projectRepository;

  public ProjectService(ProjectRepository projectRepository) {
    this.projectRepository = projectRepository;
  }

  @Override
  public void addProject(CreateProjectCommand command) {

    var project = new Project(
        UUID.randomUUID().toString(),
        command.getName(),
        command.getDescription(),
        command.getRepositoryUrl(),
        command.getDemoUrl());
    this.projectRepository.saveProject(project);
  }

  @Override
  public void updateProject(Project project) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'updateProject'");
  }

  @Override
  public void removeProject(String projectId) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'removeProject'");
  }

  @Override
  public Project obtainProject() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtainProject'");
  }

  @Override
  public List<Project> obtainProjects() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtainProjects'");
  }

}
