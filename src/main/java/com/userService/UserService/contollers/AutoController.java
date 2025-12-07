package com.userService.UserService.contollers;

import com.userService.UserService.dtos.*;
import com.userService.UserService.exceptions.UserAlreadyExistException;
import com.userService.UserService.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AutoController {

    private final AuthService authService;

    public AutoController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/sing_up")
    public ResponseEntity<SingUpResponseDto> singUp ( @RequestBody SingUpRequestDto singUpRequestDto) throws UserAlreadyExistException {
        SingUpResponseDto singUpResponseDto = new SingUpResponseDto();
        if(authService.signUp((singUpRequestDto.getEmail()), singUpRequestDto.getPassword())){
             singUpResponseDto.setRequestStatus(RequestStatus.SUCCESS);
        }else{
            singUpResponseDto.setRequestStatus(RequestStatus.FAILURE);
        }
        return new ResponseEntity<>(singUpResponseDto, HttpStatus.OK);
    }

//    @PostMapping("/login")
//    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto dto) {
//
//        String token = authService.login(dto.getEmail(), dto.getPassword());
//
//        LoginResponseDto response = new LoginResponseDto();
//        response.setRequestStatus(RequestStatus.SUCCESS);
//
//        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
//        headers.add("AUTH_TOKEN", token);
//
//        return new ResponseEntity<>(response, headers, HttpStatus.OK);
//    }
@PostMapping("/login")
public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto dto) {

    String token = authService.login(dto.getEmail(), dto.getPassword());

    LoginResponseDto response = new LoginResponseDto();
    response.setRequestStatus(RequestStatus.SUCCESS);

    MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
    headers.add("AUTH_TOKEN", token);

    return new ResponseEntity<>(response, headers, HttpStatus.OK);
}

    @GetMapping("/validate")
    public ResponseEntity<Boolean> validate(@RequestParam("token") String token) {
        boolean result = authService.validate(token);
        return ResponseEntity.ok(result);
    }

    // LOGOUT API
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String tokenHeader) {

        // Token comes as: "Bearer eyJhbGciOi..."
//        String token = tokenHeader.replace("Bearer ", "");
        String token = tokenHeader;
        authService.logout(token);

        return ResponseEntity.ok("Logout successful");
    }



}
