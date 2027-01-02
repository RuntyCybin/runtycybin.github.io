package com.nicodev.gitcv.domain.model;

public class Study {
  private final String title;
  private final String description;
  private final String institution;
  private final String startDate;
  private final String endDate;

  public Study(String title, String description, String institution, String startDate, String endDate) {
    this.title = title;
    this.description = description;
    this.institution = institution;
    this.startDate = startDate;
    this.endDate = endDate;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public String getInstitution() {
    return institution;
  }

  public String getStartDate() {
    return startDate;
  }

  public String getEndDate() {
    return endDate;
  }
}
