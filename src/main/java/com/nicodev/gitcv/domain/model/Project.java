package com.nicodev.gitcv.domain.model;

public class Project {
  private final String id;
  private final String name;
  private final String description;
  private final String repositoryUrl;
  private final String demoUrl;

  public Project(
      String id,
      String name,
      String description,
      String repositoryUrl,
      String demoUrl) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.repositoryUrl = repositoryUrl;
    this.demoUrl = demoUrl;
  }

  public String getId() {
    return id;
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
