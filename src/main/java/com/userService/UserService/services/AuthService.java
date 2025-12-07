package com.userService.UserService.services;

import com.userService.UserService.exceptions.UserAlreadyExistException;
import com.userService.UserService.models.Session;
import com.userService.UserService.models.SessionStatus;
import com.userService.UserService.models.User;
import com.userService.UserService.repositories.SessionRepository;
import com.userService.UserService.repositories.UserRepository;
import com.userService.UserService.utils.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                       SessionRepository sessionRepository,
                       BCryptPasswordEncoder encoder,
                       JwtUtil jwtUtil) {

        this.userRepository = userRepository;
        this.sessionRepository = sessionRepository;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    // --------------------- SIGNUP -------------------------
    public Boolean signUp(String email, String password) throws UserAlreadyExistException {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new UserAlreadyExistException("User with email " + email + " already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(encoder.encode(password));

        userRepository.save(user);
        return true;
    }

    // --------------------- LOGIN ---------------------------
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // 1️⃣ Generate JWT
        String token = jwtUtil.generateToken(email);

        // 2️⃣ Store session in database
        Session session = new Session();
        session.setUser(user);
        session.setToken(token);
        session.setExpiringAt(jwtUtil.extractExpiration(token)); // expiration from JWT
        session.setSessionStatus(SessionStatus.ACTIVE);

        sessionRepository.save(session);

        return token;
    }

    // --------------------- VALIDATE TOKEN ---------------------
    public boolean validate(String token) {

        Session session = sessionRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Token not found in DB"));

        if (session.getSessionStatus() == SessionStatus.ENDED) {
            return false;
        }

        String email = jwtUtil.extractEmail(token);

        return jwtUtil.validateToken(token, email);
    }


    // --------------------- LOGOUT ---------------------
    public void logout(String token) {

        Session session = sessionRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Token not found in DB"));

        session.setSessionStatus(SessionStatus.ENDED);
        sessionRepository.save(session);
    }

}
