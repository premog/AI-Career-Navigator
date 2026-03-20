package com.careernavigator.model;

import java.util.List;

public class AnalysisResult {
    private String selectedRole;
    private List<String> currentSkills;
    private List<String> requiredSkills;
    private List<String> missingSkills;
    private List<String> matchedSkills;
    private int readinessPercent;
    private List<RoadmapWeek> roadmap;

    public AnalysisResult() {}

    public String getSelectedRole() { return selectedRole; }
    public void setSelectedRole(String selectedRole) { this.selectedRole = selectedRole; }

    public List<String> getCurrentSkills() { return currentSkills; }
    public void setCurrentSkills(List<String> currentSkills) { this.currentSkills = currentSkills; }

    public List<String> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; }

    public List<String> getMissingSkills() { return missingSkills; }
    public void setMissingSkills(List<String> missingSkills) { this.missingSkills = missingSkills; }

    public List<String> getMatchedSkills() { return matchedSkills; }
    public void setMatchedSkills(List<String> matchedSkills) { this.matchedSkills = matchedSkills; }

    public int getReadinessPercent() { return readinessPercent; }
    public void setReadinessPercent(int readinessPercent) { this.readinessPercent = readinessPercent; }

    public List<RoadmapWeek> getRoadmap() { return roadmap; }
    public void setRoadmap(List<RoadmapWeek> roadmap) { this.roadmap = roadmap; }
}
