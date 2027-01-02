package com.nicodev.gitcv.domain.model;

public class Skill {
  private final String name;
  private final String category;
  private final String level;

  public Skill(String name, String category, String level) {
    this.name = name;
    this.category = category;
    this.level = level;
  }

  public String getName() {
    return name;
  }

  public String getCategory() {
    return category;
  }

  public String getLevel() {
    return level;
  }
}
