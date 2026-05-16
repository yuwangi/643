package com.example.checkin.repository;

import com.example.checkin.entity.CheckInSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CheckInSessionRepository extends JpaRepository<CheckInSession, Long> {
    List<CheckInSession> findByCreatorId(Long creatorId);
}
