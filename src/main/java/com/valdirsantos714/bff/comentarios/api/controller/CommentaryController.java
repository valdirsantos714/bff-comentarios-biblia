package com.valdirsantos714.bff.comentarios.api.controller;

import com.valdirsantos714.bff.comentarios.api.response.CommentaryResponse;
import com.valdirsantos714.bff.comentarios.mapper.CommentaryMapper;
import com.valdirsantos714.bff.comentarios.exception.ApiError;
import com.valdirsantos714.bff.comentarios.service.CommentaryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/bff-comentarios-biblia/api")
@Tag(name = "Comentários", description = "Consulta comentários bíblicos")
public class CommentaryController {

    private final CommentaryService commentaryService;
    private final CommentaryMapper mapper;

    public CommentaryController(CommentaryService commentaryService, CommentaryMapper mapper) {
        this.commentaryService = commentaryService;
        this.mapper = mapper;
    }

    @GetMapping("/commentaries")
    @Operation(
            summary = "Listar comentários",
            description = "Busca comentários pelo livro, capítulo e, opcionalmente, pelo autor"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Comentários encontrados",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CommentaryResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos ou ausentes",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Nenhum comentário encontrado",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Falha na integração com o serviço externo",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<List<CommentaryResponse>> getCommentaries(
            @Parameter(description = "Nome ou abreviação do livro bíblico", required = true, example = "Genesis")
            @RequestParam("book") String book,

            @Parameter(description = "Número do capítulo", required = true, example = "1")
            @RequestParam("chapter") Integer chapter,

            @Parameter(description = "Autor dos comentários", required = false, example = "Shedd")
            @RequestParam(value = "author", required = false) String author
    ) {
        log.info("Buscando comentários usando os seguintes parâmetros: livro={}, capítulo={}, autor={}", book, chapter, author);
        var commentaries = commentaryService.findCommentaries(book, chapter, author);
        var responseList = mapper.toResponseList(commentaries);
        return ResponseEntity.ok(responseList);
    }
}
