package com.jpmc.controller;

import com.jpmc.model.Roadmap;
import com.jpmc.service.RoadmapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/roadmap")
@CrossOrigin(origins = "*")
public class RoadmapController {

    @Autowired
    private RoadmapService roadmapService;

    @PostMapping("/generate")
    public ResponseEntity<Roadmap> generateRoadmap(@RequestBody RoadmapRequest request) {
        try {
            Roadmap roadmap = roadmapService.generateRoadmap(
                request.getExamName(),
                request.getExamDate(),
                request.getSubjects(),
                request.getQualityLevel()
            );
            return ResponseEntity.ok(roadmap);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Roadmap> getRoadmap(@PathVariable String id) {
        Roadmap roadmap = roadmapService.getRoadmap(id);
        if (roadmap != null) {
            return ResponseEntity.ok(roadmap);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<Roadmap>> getAllRoadmaps() {
        List<Roadmap> roadmaps = roadmapService.getAllRoadmaps();
        return ResponseEntity.ok(roadmaps);
    }

    public static class RoadmapRequest {
        private String examName;
        private LocalDate examDate;
        private List<String> subjects;
        private String qualityLevel;

        public RoadmapRequest() {}

        public String getExamName() { return examName; }
        public void setExamName(String examName) { this.examName = examName; }

        public LocalDate getExamDate() { return examDate; }
        public void setExamDate(LocalDate examDate) { this.examDate = examDate; }

        public List<String> getSubjects() { return subjects; }
        public void setSubjects(List<String> subjects) { this.subjects = subjects; }

        public String getQualityLevel() { return qualityLevel; }
        public void setQualityLevel(String qualityLevel) { this.qualityLevel = qualityLevel; }
    }
}