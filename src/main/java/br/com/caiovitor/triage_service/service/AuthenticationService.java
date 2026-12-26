package br.com.caiovitor.triage_service.service;

import br.com.caiovitor.triage_service.dto.LoginRequestDTO;
import br.com.caiovitor.triage_service.dto.LoginResponseDTO;
import br.com.caiovitor.triage_service.security.CustomUserDetails;
import br.com.caiovitor.triage_service.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthenticationService {


    private final JwtProvider jwtProvider;
    private final AuthenticationManager authenticationManager;

    public LoginResponseDTO loginResponse(LoginRequestDTO loginRequest){

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password()
                )
        );

       CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
       String accessToken = jwtProvider.createToken(customUserDetails.getUser());

        return new LoginResponseDTO(accessToken);
    }
}
