package com.chronotrack.service;

import com.chronotrack.dto.TimeLogRequest;
import com.chronotrack.exception.ResourceNotFoundException;
import com.chronotrack.model.TimeLog;
import com.chronotrack.model.enums.LogStatus;
import com.chronotrack.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class TimeLogService {

    private final TimeLogRepository logRepo;
    private final UserRepository userRepo;
    private final CategoryRepository categoryRepo;

    public TimeLogService(TimeLogRepository logRepo, UserRepository userRepo,
                          CategoryRepository categoryRepo) {
        this.logRepo = logRepo;
        this.userRepo = userRepo;
        this.categoryRepo = categoryRepo;
    }

    public TimeLog startLog(TimeLogRequest req) {
        TimeLog log = new TimeLog();
        log.setTaskTitle(req.getTaskTitle());
        log.setDescription(req.getDescription());
        log.setStartTime(LocalDateTime.now());
        log.setStatus(LogStatus.IN_PROGRESS);

        userRepo.findById(req.getUserId()).ifPresent(log::setUser);

        if (req.getCategoryId() != null) {
            categoryRepo.findById(req.getCategoryId()).ifPresent(log::setCategory);
        }
        return logRepo.save(log);
    }

    public TimeLog stopLog(Long id) {
        TimeLog log = logRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TimeLog not found with id: " + id));
        log.setEndTime(LocalDateTime.now());
        log.setStatus(LogStatus.COMPLETED);
        return logRepo.save(log);
    }

    public List<TimeLog> getLogsByUser(Long userId) {
        return logRepo.findByUserId(userId);
    }

    public TimeLog getLogById(Long id) {
        return logRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TimeLog not found with id: " + id));
    }
}