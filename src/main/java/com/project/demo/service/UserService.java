package com.project.demo.service;

import com.project.demo.model.User;
import com.project.demo.model.UserLog;
import com.project.demo.repository.UserLogRepository;
import com.project.demo.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserLogRepository userLogRepository;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       UserLogRepository userLogRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userLogRepository = userLogRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        // ✅ Log login
        logUserActivity(username, "127.0.0.1", "Insomnia/9.3.2", "MacOS", "Desktop");

        return user;
    }

    public String register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalStateException("Username is already taken");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        // ✅ Log registration
        logUserActivity(user.getUsername(), "127.0.0.1", "Insomnia/9.3.2", "MacOS", "Desktop");

        return "User registered successfully!";
    }

    private void logUserActivity(String username, String ip, String browser, String os, String device) {
        UserLog log = new UserLog();
        log.setUsername(username);
        log.setIp(ip);
        log.setBrowser(browser);
        log.setOs(os);
        log.setDevice(device);
        log.setTimestamp(LocalDateTime.now());

        userLogRepository.save(log);
    }
}
