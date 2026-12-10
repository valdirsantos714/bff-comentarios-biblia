package com.valdirsantos714.bff.comentarios.service;

import com.valdirsantos714.bff.comentarios.client.CommentaryClient;
import com.valdirsantos714.bff.comentarios.domain.model.Commentary;
import com.valdirsantos714.bff.comentarios.exception.ErrorCode;
import com.valdirsantos714.bff.comentarios.exception.FeignIntegrationException;
import com.valdirsantos714.bff.comentarios.mapper.CommentaryMapper;
import feign.FeignException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentaryService {

    private static final Logger log = LoggerFactory.getLogger(CommentaryService.class);

    private final CommentaryClient feignClient;
    private final CommentaryMapper mapper;

    public CommentaryService(CommentaryClient feignClient, CommentaryMapper mapper) {
        this.feignClient = feignClient;
        this.mapper = mapper;
    }

    public List<Commentary> findCommentaries(String book, Integer chapter, String author) {
        try {
            var feignResponses = feignClient.getCommentaries(book, chapter, author);
            return mapper.toDomainList(feignResponses);
        } catch (FeignException ex) {
            log.error(
                    "Erro ao buscar comentários (book={}, chapter={}, author={})",
                    book,
                    chapter,
                    author,
                    ex
            );
            String message = ex.status() == 404
                    ? ErrorCode.BFF_COMENTARIOS_007.getMessage()
                    : ErrorCode.BFF_COMENTARIOS_006.getMessage();
            throw new FeignIntegrationException(HttpStatus.valueOf(ex.status()), message, ex);
        } catch (RuntimeException ex) {
            log.error(
                    "Erro ao buscar ou mapear comentários (book={}, chapter={}, author={})",
                    book,
                    chapter,
                    author
            );
            throw new FeignIntegrationException(ErrorCode.BFF_COMENTARIOS_006.getMessage(), ex);
        }
    }

}
