package com.example.checkin.service;

import com.example.checkin.entity.CheckInRecord;
import com.example.checkin.entity.CheckInSession;
import com.example.checkin.entity.User;
import com.example.checkin.repository.CheckInRecordRepository;
import com.example.checkin.repository.CheckInSessionRepository;
import com.example.checkin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CheckInService {

    @Autowired
    private CheckInSessionRepository sessionRepository;

    @Autowired
    private CheckInRecordRepository recordRepository;

    @Autowired
    private UserRepository userRepository;

    public CheckInSession createSession(Long creatorId, String name, int durationMinutes) {
        User creator = userRepository.findById(creatorId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        CheckInSession session = new CheckInSession();
        session.setCreator(creator);
        session.setName(name);
        session.setCreatedAt(LocalDateTime.now());
        session.setExpiresAt(LocalDateTime.now().plusMinutes(durationMinutes));
        // Simple random code for QR
        session.setCode(UUID.randomUUID().toString().substring(0, 8));
        
        return sessionRepository.save(session);
    }

    public CheckInRecord checkIn(Long userId, String code) {
        // Find session by code - In real world, code might not be unique globally, but for this demo simplified
        // We can search all sessions and filter in memory or add findByCode to repo.
        // Let's assume code is somewhat unique or we iterate active sessions.
        // Better: add findByCode to Repo.
        // But I need to add that method to Repo first? I didn't add it.
        // Let's just find all sessions for now or assume I will add it. 
        // Actually, let's fetch all active sessions and match.
        // Or better, let's update repository to include findByCode.
        // For now, I'll filter in memory to avoid changing repo file in this step if possible, 
        // but `findByCode` is essential. I'll use `findAll` and stream for now to avoid compilation error if I use a method not in repo interface.
        // Wait, I can just use Example or just add it later.
        // Actually, I'll update the repo in the next step.
        // For now, let's stick to "User inputs Session ID" + "Code"? No, usually just scan QR.
        // QR contains code.
        
        List<CheckInSession> sessions = sessionRepository.findAll();
        CheckInSession session = sessions.stream()
                .filter(s -> s.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("无效的签到码"));

        if (LocalDateTime.now().isAfter(session.getExpiresAt())) {
            throw new RuntimeException("签到已过期");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        if (recordRepository.findByUserIdAndSessionId(userId, session.getId()).isPresent()) {
            throw new RuntimeException("您已在此课程签到过，无需重复签到");
        }

        CheckInRecord record = new CheckInRecord();
        record.setUser(user);
        record.setSession(session);
        record.setCheckInTime(LocalDateTime.now());

        return recordRepository.save(record);
    }

    public List<CheckInSession> getSessionsByCreator(Long creatorId) {
        return sessionRepository.findByCreatorId(creatorId);
    }

    public List<CheckInRecord> getRecordsBySession(Long sessionId) {
        return recordRepository.findBySessionId(sessionId);
    }
    
    public List<CheckInRecord> getRecordsByUser(Long userId) {
        return recordRepository.findByUserId(userId);
    }
}
