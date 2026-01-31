package com.jpmc.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Roadmap {
    private String id;
    private String examName;
    private LocalDate examDate;
    private LocalDate startDate;
    private int totalDays;
    private List<String> subjects;
    private Map<LocalDate, DailyPlan> dailyPlans;
    private String qualityLevel;

    public Roadmap() {}

    public Roadmap(String id, String examName, LocalDate examDate, LocalDate startDate,
                   int totalDays, List<String> subjects, Map<LocalDate, DailyPlan> dailyPlans,
                   String qualityLevel) {
        this.id = id;
        this.examName = examName;
        this.examDate = examDate;
        this.startDate = startDate;
        this.totalDays = totalDays;
        this.subjects = subjects;
        this.dailyPlans = dailyPlans;
        this.qualityLevel = qualityLevel;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public int getTotalDays() { return totalDays; }
    public void setTotalDays(int totalDays) { this.totalDays = totalDays; }

    public List<String> getSubjects() { return subjects; }
    public void setSubjects(List<String> subjects) { this.subjects = subjects; }

    public Map<LocalDate, DailyPlan> getDailyPlans() { return dailyPlans; }
    public void setDailyPlans(Map<LocalDate, DailyPlan> dailyPlans) { this.dailyPlans = dailyPlans; }

    public String getQualityLevel() { return qualityLevel; }
    public void setQualityLevel(String qualityLevel) { this.qualityLevel = qualityLevel; }

    public static class DailyPlan {
        private LocalDate date;
        private List<SubjectPlan> subjectPlans;
        private int totalStudyHours;
        private String focusArea;

        public DailyPlan() {}

        public DailyPlan(LocalDate date, List<SubjectPlan> subjectPlans,
                        int totalStudyHours, String focusArea) {
            this.date = date;
            this.subjectPlans = subjectPlans;
            this.totalStudyHours = totalStudyHours;
            this.focusArea = focusArea;
        }

        // Getters and Setters
        public LocalDate getDate() { return date; }
        public void setDate(LocalDate date) { this.date = date; }

        public List<SubjectPlan> getSubjectPlans() { return subjectPlans; }
        public void setSubjectPlans(List<SubjectPlan> subjectPlans) { this.subjectPlans = subjectPlans; }

        public int getTotalStudyHours() { return totalStudyHours; }
        public void setTotalStudyHours(int totalStudyHours) { this.totalStudyHours = totalStudyHours; }

        public String getFocusArea() { return focusArea; }
        public void setFocusArea(String focusArea) { this.focusArea = focusArea; }
    }

    public static class SubjectPlan {
        private String subject;
        private List<String> topics;
        private int studyHours;
        private String priority;

        public SubjectPlan() {}

        public SubjectPlan(String subject, List<String> topics, int studyHours, String priority) {
            this.subject = subject;
            this.topics = topics;
            this.studyHours = studyHours;
            this.priority = priority;
        }

        // Getters and Setters
        public String getSubject() { return subject; }
        public void setSubject(String subject) { this.subject = subject; }

        public List<String> getTopics() { return topics; }
        public void setTopics(List<String> topics) { this.topics = topics; }

        public int getStudyHours() { return studyHours; }
        public void setStudyHours(int studyHours) { this.studyHours = studyHours; }

        public String getPriority() { return priority; }
        public void setPriority(String priority) { this.priority = priority; }
    }
}