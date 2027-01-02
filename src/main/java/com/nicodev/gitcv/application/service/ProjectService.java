package com.nicodev.gitcv.application.service;

import com.nicodev.gitcv.application.port.in.ProjectUseCase;
import com.nicodev.gitcv.application.port.out.ProjectRepository;

public class ProjectService implements ProjectUseCase {

  private final ProjectRepository projectRepository;

  public ProjectService(ProjectRepository projectRepository) {
    this.projectRepository = projectRepository;
  }

  @Override
  public void addProject() {
    this.projectRepository.saveProject(null);
  }

  @Override
  public void updateProject() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'updateProject'");
  }

  @Override
  public void removeProject() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'removeProject'");
  }

  @Override
  public void obtainProject() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtainProject'");
  }

  @Override
  public void obtainProjects() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtainProjects'");
  }

}
