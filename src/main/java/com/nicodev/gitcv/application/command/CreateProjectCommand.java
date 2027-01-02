package com.nicodev.gitcv.application.command;

public class CreateProjectCommand {
  private final String name;
  private final String description;
  private final String repositoryUrl;
  private final String demoUrl;

  public CreateProjectCommand(String name, String description, String repositoryUrl, String demoUrl) {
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
