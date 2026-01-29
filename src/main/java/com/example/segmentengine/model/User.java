package com.example.segmentengine.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
    @Id
    private Long id;

    private Integer age;

    private String country;

    private Integer score;

    @Column(name = "is_active")
    private Boolean isActive;

    public User() {
    }

    public User(Long id, Integer age, String country, Integer score, Boolean isActive) {
        this.id = id;
        this.age = age;
        this.country = country;
        this.score = score;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public Integer getAge() {
        return age;
    }

    public String getCountry() {
        return country;
    }

    public Integer getScore() {
        return score;
    }

    public Boolean getIsActive() {
        return isActive;
    }
}
