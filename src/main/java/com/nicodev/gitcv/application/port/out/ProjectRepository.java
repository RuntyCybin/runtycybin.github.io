package com.nicodev.gitcv.application.port.out;

import java.util.List;

import com.nicodev.gitcv.domain.model.Project;

public interface ProjectRepository {

  void saveProject(Project project);

  void updateProject(Project project);

  void deleteProject(Project project);

  Project getProject(Long id);

  List<Project> listProjects();
}
