package com.yaongmeow.webhook.schedule.domain;

import com.yaongmeow.webhook.user.domain.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Entity
@Table(name = "schedules")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "repeat_flag", nullable = false)
    private boolean repeatFlag;

    @Column(name = "content", length = 255)
    private String content;

    @Column(name = "alert_time")
    private LocalTime alertTime;

    @Column(name = "schedule_date")
    private LocalDate scheduleDate;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "url", length = 255)
    private String url;

    @OneToOne(mappedBy = "schedule", fetch = FetchType.LAZY)
    private RepeatInfo repeatInfo;

    @Builder
    public Schedule(
            User user,
            String name,
            boolean repeatFlag,
            String content,
            LocalTime alertTime,
            LocalDate scheduleDate,
            String url
    ) {
        this.user = user;
        this.name = name;
        this.repeatFlag = repeatFlag;
        this.content = content;
        this.alertTime = alertTime;
        this.scheduleDate = scheduleDate;
        this.url = url;
    }

    public void assignRepeatInfo(RepeatInfo repeatInfo) {
        this.repeatInfo = repeatInfo;
    }
}
