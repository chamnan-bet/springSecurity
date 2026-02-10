package com.example.IMS.controller.api;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.example.IMS.request.AuthRequest;
import com.example.IMS.service.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    private final AuthenticationManager authManager;
    private final JwtService jwtService; 

    public AuthController(AuthenticationManager am, JwtService jwt){
        this.authManager = am; 
        this.jwtService = jwt; 
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request){
        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        String accessToken = jwtService.generateToken((UserDetails) auth.getPrincipal());
        String refreshToken = jwtService.generateRefreshToken(auth.getName()); 

        return ResponseEntity.ok(Map.of( 
            "success", true, 
            "accessToken", accessToken, 
            "refreshToken", refreshToken 
        ));
    }


}