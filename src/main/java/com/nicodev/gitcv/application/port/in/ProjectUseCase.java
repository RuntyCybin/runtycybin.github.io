package com.nicodev.gitcv.application.port.in;

import java.util.List;

import com.nicodev.gitcv.application.command.CreateProjectCommand;
import com.nicodev.gitcv.domain.model.Project;

public interface ProjectUseCase {

  void addProject(CreateProjectCommand command);

  void updateProject(Project project);

  void removeProject(String projectId);

  Project obtainProject();

  List<Project> obtainProjects();
}
