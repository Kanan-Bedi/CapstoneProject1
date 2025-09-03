package com.project.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;


    @Entity
    @Table(name = "user_logs")
    public class UserLog {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String username;
        private String ip;
        private String browser;
        private String os;
        private String device;

        private LocalDateTime timestamp;

        // ✅ Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getIp() { return ip; }
        public void setIp(String ip) { this.ip = ip; }

        public String getBrowser() { return browser; }
        public void setBrowser(String browser) { this.browser = browser; }

        public String getOs() { return os; }
        public void setOs(String os) { this.os = os; }

        public String getDevice() { return device; }
        public void setDevice(String device) { this.device = device; }

        public LocalDateTime getTimestamp() { return timestamp; }
        public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    }
