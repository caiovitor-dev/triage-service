package br.com.caiovitor.triage_service.controller;

import br.com.caiovitor.triage_service.dto.LoginRequestDTO;
import br.com.caiovitor.triage_service.dto.LoginResponseDTO;
import br.com.caiovitor.triage_service.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest){

        LoginResponseDTO loginResponse = authenticationService.loginResponse(loginRequest);
        return ResponseEntity.ok(loginResponse);
    }
}
