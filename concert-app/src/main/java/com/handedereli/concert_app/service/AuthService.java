package com.handedereli.concert_app.service;


import com.handedereli.concert_app.dto.request.LoginRequest;
import com.handedereli.concert_app.dto.response.LoginResponse;
import com.handedereli.concert_app.dto.request.SignUpRequest;
import com.handedereli.concert_app.dto.response.SignUpResponse;
import com.handedereli.concert_app.entities.User;
import com.handedereli.concert_app.exceptions.UserNotFoundException;
import com.handedereli.concert_app.jwt.JwtService;
import com.handedereli.concert_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final BCryptPasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthenticationProvider authenticationProvider;
    private final JwtService jwtService;


    public LoginResponse login(LoginRequest request) throws UserNotFoundException {
        try{
            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());
            authenticationProvider.authenticate(auth);
            Optional<User> optionalUser = userRepository.findByUsername(request.getUsername());
            String accessToken = jwtService.generateToken(optionalUser.get());
                return new LoginResponse(accessToken,optionalUser.get().getUsername());
        }catch(Exception e){
            System.out.println(e.getMessage());
            throw new UserNotFoundException();
        }
    }

    public SignUpResponse signup(SignUpRequest signupRequest) {
        try {
            User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setEmail(signupRequest.getEmail());
        user.setBudget(signupRequest.getBudget());
        user.setRoles(List.of("USER"));
        userRepository.save(user);
        SignUpResponse response = new SignUpResponse();
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setMessage("User registered successfully");
        return response;}
        catch (Exception e){
            System.out.println(e.getMessage());
            return null;
        }
    }

}
