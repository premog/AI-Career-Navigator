package com.careernavigator.model;

import java.util.List;

public class RoadmapWeek {
    private int weekNumber;
    private String topic;
    private String description;
    private List<String> resources;
    private String miniProject;

    public RoadmapWeek() {}

    public RoadmapWeek(int weekNumber, String topic, String description, List<String> resources, String miniProject) {
        this.weekNumber = weekNumber;
        this.topic = topic;
        this.description = description;
        this.resources = resources;
        this.miniProject = miniProject;
    }

    public int getWeekNumber() { return weekNumber; }
    public void setWeekNumber(int weekNumber) { this.weekNumber = weekNumber; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getResources() { return resources; }
    public void setResources(List<String> resources) { this.resources = resources; }

    public String getMiniProject() { return miniProject; }
    public void setMiniProject(String miniProject) { this.miniProject = miniProject; }
}
