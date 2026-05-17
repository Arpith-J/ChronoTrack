package com.chronotrack.dto;

import java.time.LocalDate;
import java.util.Map;

public class ProductivityReport {

    private LocalDate date;
    private long totalMinutes;
    private Map<String, Long> minutesByCategory;
    private String mostProductiveCategory;

    public ProductivityReport(LocalDate date, long totalMinutes, Map<String, Long> minutesByCategory, String mostProductiveCategory) {
        this.date = date;
        this.totalMinutes = totalMinutes;
        this.minutesByCategory = minutesByCategory;
        this.mostProductiveCategory = mostProductiveCategory;
    }

    public LocalDate getDate() { return date; }
    public long getTotalMinutes() { return totalMinutes; }
    public Map<String, Long> getMinutesByCategory() { return minutesByCategory; }
    public String getMostProductiveCategory() { return mostProductiveCategory; }
}