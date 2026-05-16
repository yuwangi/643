package com.example.checkin.entity;

import javax.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "check_in_records")
public class CheckInRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private CheckInSession session;

    @Column(nullable = false)
    private LocalDateTime checkInTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public CheckInSession getSession() {
        return session;
    }

    public void setSession(CheckInSession session) {
        this.session = session;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }
}
