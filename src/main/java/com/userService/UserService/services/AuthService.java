package com.userService.UserService.services;

import com.userService.UserService.exceptions.UserAlreadyExistException;
import com.userService.UserService.models.User;
import com.userService.UserService.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private  UserRepository  userRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public AuthService(UserRepository userRepository,
                       BCryptPasswordEncoder bCryptPasswordEncoder){
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
    public Boolean singUp(String email, String password) throws UserAlreadyExistException {
        if(userRepository.findByEmail(email).isPresent()){
            throw new UserAlreadyExistException("User with email"+ email +  "Already exit");
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));
       User data =  userRepository.save(user);
       System.out.println("data save to database:"+ data);
        return true;
    }

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!bCryptPasswordEncoder.matches(password, user.getPassword())) {
            throw new WrongThreadException("Invalid password");
        }

        return "dummy-jwt-token";  // Generate actual JWT later
    }
}
