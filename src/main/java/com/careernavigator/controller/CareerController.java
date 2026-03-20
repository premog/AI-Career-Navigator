package com.careernavigator.controller;

import com.careernavigator.model.AnalysisResult;
import com.careernavigator.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class CareerController {

    private final ResumeParserService parserService;
    private final SkillExtractorService extractorService;
    private final GapAnalysisService gapService;
    private final RoadmapService roadmapService;
    private final SkillDatabase skillDatabase;

    public CareerController(ResumeParserService parserService,
                            SkillExtractorService extractorService,
                            GapAnalysisService gapService,
                            RoadmapService roadmapService,
                            SkillDatabase skillDatabase) {
        this.parserService = parserService;
        this.extractorService = extractorService;
        this.gapService = gapService;
        this.roadmapService = roadmapService;
        this.skillDatabase = skillDatabase;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("roles", skillDatabase.getRoles());
        return "index";
    }

    @PostMapping("/analyze")
    public String analyze(@RequestParam("resume") MultipartFile file,
                          @RequestParam("role") String role,
                          RedirectAttributes redirectAttributes) {
        try {
            if (file.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Please upload a resume file.");
                return "redirect:/";
            }

            String resumeText = parserService.parseResume(file);
            List<String> skills = extractorService.extractSkills(resumeText);
            AnalysisResult result = gapService.analyze(skills, role);
            result.setRoadmap(roadmapService.generateRoadmap(result.getMissingSkills()));

            redirectAttributes.addFlashAttribute("result", result);
            return "redirect:/results";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error processing resume: " + e.getMessage());
            return "redirect:/";
        }
    }

    @GetMapping("/results")
    public String results(Model model) {
        if (!model.containsAttribute("result")) {
            return "redirect:/";
        }
        return "results";
    }
}
