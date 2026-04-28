package com.example.springbootdemo.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "my_subscribers")
public class Subscriber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_email")
    private String email;

    @Column(name = "valid_email", length = 1)
    private String validEmail;   // Y / N

    @Column(name = "active", length = 1)
    private String active;       // Y / N

    @Column(name = "created_datetime", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdDatetime;

    public void setEmail(String email) {
        this.email = email;
    }

    public void setValidEmail(String y) {
        this.validEmail = y;
    }

    public void setActive(String y) {
        this.active = y;
    }

    public void setCreatedDatetime(LocalDateTime now) {
    }

    public String getActive() {
        return active;
    }
    // getters setters
}
