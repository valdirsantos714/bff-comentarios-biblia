package com.valdirsantos714.bff.comentarios.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.valdirsantos714.bff.comentarios.constants.JsonPropertyConstants;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "CommentaryResponse", description = "Comentário bíblico retornado pela API")
public record CommentaryResponse(
        @Schema(description = "Identificador único do comentário", example = "1")
        @JsonProperty(JsonPropertyConstants.ID)
        Long id,

        @Schema(description = "Texto do comentário", example = "Só Jesus Salva")
        @JsonProperty(JsonPropertyConstants.COMMENTARY)
        String commentary
) {
}
