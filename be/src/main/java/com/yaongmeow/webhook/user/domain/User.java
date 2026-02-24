package com.yaongmeow.webhook.user.domain;

import com.yaongmeow.webhook.schedule.domain.Schedule;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @Column(name = "id", nullable = false, length = 255)
    private String id;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @OneToMany(mappedBy = "user")
    private final List<Schedule> schedules = new ArrayList<>();

    @Builder
    public User(String id, String password) {
        this.id = id;
        this.password = password;
    }

    public void changePassword(String password) {
        this.password = password;
    }
}
