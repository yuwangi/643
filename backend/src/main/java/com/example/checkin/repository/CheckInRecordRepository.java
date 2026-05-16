package com.example.checkin.repository;

import com.example.checkin.entity.CheckInRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CheckInRecordRepository extends JpaRepository<CheckInRecord, Long> {
    List<CheckInRecord> findBySessionId(Long sessionId);
    List<CheckInRecord> findByUserId(Long userId);
    Optional<CheckInRecord> findByUserIdAndSessionId(Long userId, Long sessionId);
}
