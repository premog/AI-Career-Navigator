package com.careernavigator.service;

import com.careernavigator.model.RoadmapWeek;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RoadmapService {

    private final SkillDatabase skillDatabase;

    public RoadmapService(SkillDatabase skillDatabase) {
        this.skillDatabase = skillDatabase;
    }

    public List<RoadmapWeek> generateRoadmap(List<String> missingSkills) {
        List<RoadmapWeek> roadmap = new ArrayList<>();
        if (missingSkills.isEmpty()) return roadmap;

        // Distribute skills across weeks (1-2 skills per week)
        int weekNum = 1;
        for (int i = 0; i < missingSkills.size(); i++) {
            String skill = missingSkills.get(i);
            String resources = skillDatabase.getResource(skill);
            String project = skillDatabase.getProject(skill);

            // Parse resources string into list
            List<String> resourceList = new ArrayList<>();
            for (String r : resources.split("\\|")) {
                resourceList.add(r.trim());
            }

            String desc = getWeekDescription(weekNum, missingSkills.size(), skill);

            RoadmapWeek week = new RoadmapWeek(weekNum, skill, desc, resourceList, project);
            roadmap.add(week);
            weekNum++;
        }
        return roadmap;
    }

    private String getWeekDescription(int week, int total, String skill) {
        if (week <= 2) {
            return "Foundation Phase: Start with " + skill + " fundamentals. Focus on understanding core concepts through tutorials and hands-on practice.";
        } else if (week <= total * 0.5) {
            return "Building Phase: Dive deeper into " + skill + ". Work through exercises and begin applying concepts in small projects.";
        } else if (week <= total * 0.8) {
            return "Application Phase: Apply " + skill + " to real-world scenarios. Focus on building projects and solving practical problems.";
        } else {
            return "Mastery Phase: Solidify your " + skill + " knowledge. Work on complex projects and prepare for interview questions.";
        }
    }
}
