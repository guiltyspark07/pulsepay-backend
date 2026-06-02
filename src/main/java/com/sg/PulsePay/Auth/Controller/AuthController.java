package com.sg.PulsePay.Auth.Controller;


import com.sg.PulsePay.Auth.Dto.LoginRequestDTO;
import com.sg.PulsePay.Auth.Dto.LoginResponseDTO;
import com.sg.PulsePay.Auth.Dto.RegisterRequestDTO;
import com.sg.PulsePay.Auth.Dto.RegisterResponseDTO;
import com.sg.PulsePay.Auth.Service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO request){
        try{
            LoginResponseDTO loginResponseDTO = userService.loginAttempt(request);
            if(loginResponseDTO.isErrorFlag()){
                log.info("Error Exists : "+loginResponseDTO.getErrorDesc());
                return ResponseEntity.badRequest().body(loginResponseDTO.getErrorDesc());
            }
            return ResponseEntity.ok("User Login Successfull "+loginResponseDTO.getId()+" Name "+loginResponseDTO.toString());
        }catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO request){
        try{
            RegisterResponseDTO registerResponseDTO = userService.registerAttempt(request);
            if(registerResponseDTO.isErrorFlag()){
                log.info("Error Exists : "+registerResponseDTO.getErrorDesc());
                return ResponseEntity.badRequest().body(registerResponseDTO.getErrorDesc());
            }
            return ResponseEntity.ok("User Register Successfully  "+registerResponseDTO.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
