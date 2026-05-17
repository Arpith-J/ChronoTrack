package com.chronotrack.repository;

import com.chronotrack.model.TimeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface TimeLogRepository extends JpaRepository<TimeLog, Long> {

    List<TimeLog> findByUserId(Long userId);

    @Query("SELECT t FROM TimeLog t WHERE t.user.id = :userId AND CAST(t.startTime AS date) = :date")
    List<TimeLog> findByUserIdAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
}