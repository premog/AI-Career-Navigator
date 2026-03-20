package com.careernavigator.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SkillExtractorService {

    private final SkillDatabase skillDatabase;

    public SkillExtractorService(SkillDatabase skillDatabase) {
        this.skillDatabase = skillDatabase;
    }

    public List<String> extractSkills(String resumeText) {
        String lowerText = resumeText.toLowerCase();
        Set<String> foundSkills = new LinkedHashSet<>();
        Map<String, List<String>> aliases = skillDatabase.getSkillAliases();

        for (Map.Entry<String, List<String>> entry : aliases.entrySet()) {
            String canonicalSkill = entry.getKey();
            for (String alias : entry.getValue()) {
                if (containsSkillMatch(lowerText, alias.toLowerCase())) {
                    foundSkills.add(canonicalSkill);
                    break;
                }
            }
        }
        return new ArrayList<>(foundSkills);
    }

    private boolean containsSkillMatch(String text, String skill) {
        int idx = text.indexOf(skill);
        while (idx != -1) {
            boolean startOk = (idx == 0) || !Character.isLetterOrDigit(text.charAt(idx - 1));
            int endIdx = idx + skill.length();
            boolean endOk = (endIdx >= text.length()) || !Character.isLetterOrDigit(text.charAt(endIdx));
            if (startOk && endOk) return true;
            idx = text.indexOf(skill, idx + 1);
        }
        return false;
    }
}
