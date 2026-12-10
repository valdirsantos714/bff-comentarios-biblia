package com.valdirsantos714.bff.comentarios.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "ApiError", description = "Estrutura padronizada retornada em falhas da API")
public record ApiError(
        @Schema(description = "Data e hora em que o erro ocorreu", example = "2026-12-10T16:47:07Z")
        Instant timestamp,

        @Schema(description = "Código HTTP do erro", example = "404")
        int status,

        @Schema(description = "Código interno do erro", example = "BFF_COMENTARIOS_007")
        String code,

        @Schema(description = "Descrição amigável do erro", example = "Nenhum comentário encontrado para os parâmetros fornecidos")
        String message,

        @Schema(description = "Caminho da requisição que originou o erro", example = "/bff-comentarios-biblia/api/commentaries")
        String path
) {
}
