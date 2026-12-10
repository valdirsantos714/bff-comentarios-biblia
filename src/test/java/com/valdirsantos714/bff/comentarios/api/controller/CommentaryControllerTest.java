package com.valdirsantos714.bff.comentarios.api.controller;

import com.valdirsantos714.bff.comentarios.fixture.CommentaryFixture;
import com.valdirsantos714.bff.comentarios.mapper.CommentaryMapper;
import com.valdirsantos714.bff.comentarios.service.CommentaryService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CommentaryControllerTest {

    private final CommentaryService service = mock(CommentaryService.class);
    private final CommentaryMapper mapper = mock(CommentaryMapper.class);
    private final CommentaryController controller = new CommentaryController(service, mapper);

    @Test
    void givenValidParametersWhenGetCommentariesThenReturnsOkResponse() {
        var commentaries = CommentaryFixture.domainList();
        var responses = CommentaryFixture.responseList();
        when(service.findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, CommentaryFixture.AUTHOR)).thenReturn(commentaries);
        when(mapper.toResponseList(commentaries)).thenReturn(responses);

        var result = controller.getCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, CommentaryFixture.AUTHOR);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(responses, result.getBody());
        verify(service).findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, CommentaryFixture.AUTHOR);
        verify(mapper).toResponseList(commentaries);
    }

    @Test
    void givenNoAuthorWhenGetCommentariesThenPassesNullAuthor() {
        var commentaries = CommentaryFixture.domainList();
        var responses = CommentaryFixture.responseList();
        when(service.findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null)).thenReturn(commentaries);
        when(mapper.toResponseList(commentaries)).thenReturn(responses);

        var result = controller.getCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        verify(service).findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null);
    }
}
