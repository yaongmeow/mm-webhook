package com.yaongmeow.webhook.schedule.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "repeat_info")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RepeatInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "schedule_id", nullable = false, unique = true)
    private Schedule schedule;

    @Column(name = "mon", nullable = false)
    private boolean mon;

    @Column(name = "tue", nullable = false)
    private boolean tue;

    @Column(name = "wed", nullable = false)
    private boolean wed;

    @Column(name = "thu", nullable = false)
    private boolean thu;

    @Column(name = "fri", nullable = false)
    private boolean fri;

    @Column(name = "sat", nullable = false)
    private boolean sat;

    @Column(name = "sun", nullable = false)
    private boolean sun;

    @Builder
    public RepeatInfo(
            Schedule schedule,
            boolean mon,
            boolean tue,
            boolean wed,
            boolean thu,
            boolean fri,
            boolean sat,
            boolean sun
    ) {
        this.schedule = schedule;
        this.mon = mon;
        this.tue = tue;
        this.wed = wed;
        this.thu = thu;
        this.fri = fri;
        this.sat = sat;
        this.sun = sun;
    }
}
