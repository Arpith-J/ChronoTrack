package com.chronotrack.service;

import com.chronotrack.dto.ProductivityReport;
import com.chronotrack.model.TimeLog;
import com.chronotrack.repository.TimeLogRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductivityService {

    private final TimeLogRepository logRepo;

    public ProductivityService(TimeLogRepository logRepo) {
        this.logRepo = logRepo;
    }

    public ProductivityReport generateDailyReport(Long userId, LocalDate date) {
        List<TimeLog> logs = logRepo.findByUserIdAndDate(userId, date);

        long totalMinutes = logs.stream()
                .mapToLong(TimeLog::getDurationMinutes)
                .sum();

        Map<String, Long> byCategory = logs.stream()
                .filter(l -> l.getCategory() != null)
                .collect(Collectors.groupingBy(
                        l -> l.getCategory().getName(),
                        Collectors.summingLong(TimeLog::getDurationMinutes)
                ));

        String mostProductive = byCategory.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No data");

        return new ProductivityReport(date, totalMinutes, byCategory, mostProductive);
    }
}