package com.bacelar.budgetingai.infrastructure.http.request;

import jakarta.validation.constraints.NotBlank;

public record AiTextRequest(
        @NotBlank(message = "A mensagem é obrigatória.") String message) {
}
