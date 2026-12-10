package com.valdirsantos714.bff.comentarios.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.valdirsantos714.bff.comentarios.constants.JsonPropertyConstants;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "CommentaryClientResponse", description = "Resposta do serviço externo de comentários")
@JsonIgnoreProperties(ignoreUnknown = true)
public record CommentaryClientResponse(
        @Schema(description = "Identificador único do comentário", example = "1")
        @JsonProperty(JsonPropertyConstants.ID) Long id,

        @Schema(description = "Texto original fornecido pelo serviço externo", example = "Só Jesus Salva")
        @JsonProperty(JsonPropertyConstants.TEXT)
        String text
) {
}
