package com.nicodev.gitcv.application.command;

public record CreateProjectCommand(
    String name,
    String description,
    String repositoryUrl,
    String demoUrl) {
  public CreateProjectCommand(String name,
      String description,
      String repositoryUrl,
      String demoUrl) {
    this.name = name;
    this.description = description;
    this.repositoryUrl = repositoryUrl;
    this.demoUrl = demoUrl;
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  public String getRepositoryUrl() {
    return repositoryUrl;
  }

  public String getDemoUrl() {
    return demoUrl;
  }
}
