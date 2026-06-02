package com.sg.PulsePay.Auth.Service;

import com.sg.PulsePay.Auth.Dto.LoginRequestDTO;
import com.sg.PulsePay.Auth.Dto.LoginResponseDTO;
import com.sg.PulsePay.Auth.Dto.RegisterRequestDTO;
import com.sg.PulsePay.Auth.Dto.RegisterResponseDTO;
import com.sg.PulsePay.Auth.Entity.Role;
import com.sg.PulsePay.Auth.Entity.User;
import com.sg.PulsePay.Auth.Repository.UserRepository;
import com.sg.PulsePay.Auth.Util.PasswordHasher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    private final PasswordHasher passwordHasher;
    public UserService(UserRepository userRepository, PasswordHasher passwordHasher){
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    };


    public LoginResponseDTO loginAttempt(LoginRequestDTO loginRequestDTO){
            LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
            User tempUser = userRepository.findByEmail(loginRequestDTO.getEmail()).orElse(null);
            if(tempUser != null){

                if(passwordHasher.matchPass(loginRequestDTO.getPassword(), tempUser.getPassword())){
                    loginResponseDTO.setId(tempUser.getId());
                    loginResponseDTO.setEmail(loginRequestDTO.getEmail());
                    loginResponseDTO.setName(tempUser.getName());
                    loginResponseDTO.setRole(tempUser.getRole());

                }else{
                    loginResponseDTO.setErrorFlag(true);
                    loginResponseDTO.setErrorDesc("Credentials are not correct, Kindly retry");
                }

            }
            return loginResponseDTO;
    }

    public RegisterResponseDTO registerAttempt(RegisterRequestDTO registerRequestDTO){
        RegisterResponseDTO registerResponseDTO = new RegisterResponseDTO();

        if(!userRepository.existsByEmail(registerRequestDTO.getEmail())){
            String hashedPass = passwordHasher.hashPass(registerRequestDTO.getPassword());
            User tempUser = new User();
            tempUser.setEmail(registerRequestDTO.getEmail());
            tempUser.setPassword(hashedPass);
            tempUser.setName(registerRequestDTO.getName());
            tempUser.setRole(Role.USER);
            User savedUser = userRepository.save(tempUser);

            registerResponseDTO.setId(savedUser.getId());
            registerResponseDTO.setEmail(savedUser.getEmail());
            registerResponseDTO.setName(savedUser.getName());
            registerResponseDTO.setRole(savedUser.getRole());
            registerResponseDTO.setCreatedAt(savedUser.getCreatedAt());

            return  registerResponseDTO;

        }else{
            registerResponseDTO.setErrorFlag(true);
            registerResponseDTO.setErrorDesc("Email already exists");
            return registerResponseDTO;
        }


    }



}
