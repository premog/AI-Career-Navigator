package com.careernavigator.service;

import com.careernavigator.model.AnalysisResult;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GapAnalysisService {

    private final SkillDatabase skillDatabase;

    public GapAnalysisService(SkillDatabase skillDatabase) {
        this.skillDatabase = skillDatabase;
    }

    public AnalysisResult analyze(List<String> userSkills, String role) {
        List<String> required = skillDatabase.getRequiredSkills(role);
        Set<String> userSkillSet = new HashSet<>(userSkills);

        List<String> matched = required.stream()
                .filter(userSkillSet::contains)
                .collect(Collectors.toList());

        List<String> missing = required.stream()
                .filter(s -> !userSkillSet.contains(s))
                .collect(Collectors.toList());

        int readiness = required.isEmpty() ? 0 :
                (int) Math.round((double) matched.size() / required.size() * 100);

        AnalysisResult result = new AnalysisResult();
        result.setSelectedRole(role);
        result.setCurrentSkills(userSkills);
        result.setRequiredSkills(required);
        result.setMatchedSkills(matched);
        result.setMissingSkills(missing);
        result.setReadinessPercent(readiness);
        return result;
    }
}
