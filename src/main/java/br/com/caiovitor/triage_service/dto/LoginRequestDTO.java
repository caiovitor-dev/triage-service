package br.com.caiovitor.triage_service.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(

        @NotBlank(message = "")
        String email,

        @NotBlank(message = "")
        String password
){
}
