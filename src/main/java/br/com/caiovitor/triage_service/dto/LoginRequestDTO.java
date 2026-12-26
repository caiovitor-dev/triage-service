package br.com.caiovitor.triage_service.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(

        @NotBlank(message = "cannot be blank")
        String email,

        @NotBlank(message = "cannot be blank")
        String password
){
}
