package com.valdirsantos714.bff.comentarios.service;

import com.valdirsantos714.bff.comentarios.client.CommentaryClient;
import com.valdirsantos714.bff.comentarios.exception.ErrorCode;
import com.valdirsantos714.bff.comentarios.exception.FeignIntegrationException;
import com.valdirsantos714.bff.comentarios.fixture.CommentaryFixture;
import com.valdirsantos714.bff.comentarios.mapper.CommentaryMapper;
import feign.FeignException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CommentaryServiceTest {

    private final CommentaryClient feignClient = mock(CommentaryClient.class);
    private final CommentaryMapper mapper = mock(CommentaryMapper.class);
    private final CommentaryService service = new CommentaryService(feignClient, mapper);

    @Test
    void givenValidParametersWhenFindCommentariesThenReturnsMappedCommentaries() {
        var responses = CommentaryFixture.clientResponseList();
        var expected = CommentaryFixture.domainList();
        when(feignClient.getCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, CommentaryFixture.AUTHOR)).thenReturn(responses);
        when(mapper.toDomainList(responses)).thenReturn(expected);

        var result = service.findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, CommentaryFixture.AUTHOR);

        assertEquals(expected, result);
        verify(feignClient).getCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, CommentaryFixture.AUTHOR);
        verify(mapper).toDomainList(responses);
    }

    @Test
    void givenRuntimeFailureWhenFindCommentariesThenThrowsIntegrationExceptionWithDefaultStatus() {
        RuntimeException cause = new RuntimeException("Runtime failure");
        when(feignClient.getCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null)).thenThrow(cause);

        FeignIntegrationException exception = assertThrows(
                FeignIntegrationException.class,
                () -> service.findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null)
        );

        assertEquals(cause, exception.getCause());
        assertEquals(500, exception.getStatus().value());
        assertEquals(ErrorCode.BFF_COMENTARIOS_006.getMessage(), exception.getMessage());
    }

    @Test
    void givenFeign404WhenFindCommentariesThenReturnsNotFoundIntegrationException() {
        FeignException cause = mock(FeignException.class);
        when(cause.status()).thenReturn(404);
        when(feignClient.getCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null)).thenThrow(cause);

        FeignIntegrationException exception = assertThrows(
                FeignIntegrationException.class,
                () -> service.findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null)
        );

        assertEquals(404, exception.getStatus().value());
        assertEquals(ErrorCode.BFF_COMENTARIOS_007.getMessage(), exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void givenFeign503WhenFindCommentariesThenReturnsOriginalStatusAndIntegrationMessage() {
        FeignException cause = mock(FeignException.class);
        when(cause.status()).thenReturn(503);
        when(feignClient.getCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null)).thenThrow(cause);

        FeignIntegrationException exception = assertThrows(
                FeignIntegrationException.class,
                () -> service.findCommentaries(CommentaryFixture.BOOK, CommentaryFixture.CHAPTER, null)
        );

        assertEquals(503, exception.getStatus().value());
        assertEquals(ErrorCode.BFF_COMENTARIOS_006.getMessage(), exception.getMessage());
    }
}
