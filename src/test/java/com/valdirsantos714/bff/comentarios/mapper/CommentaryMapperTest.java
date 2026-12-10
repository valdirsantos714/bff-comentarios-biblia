package com.valdirsantos714.bff.comentarios.mapper;

import com.valdirsantos714.bff.comentarios.client.dto.CommentaryClientResponse;
import com.valdirsantos714.bff.comentarios.fixture.CommentaryFixture;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CommentaryMapperTest {

    private final CommentaryMapper mapper = Mappers.getMapper(CommentaryMapper.class);

    @Test
    void givenFeignResponseWhenToDomainThenMapsAndTrimsText() {
        var result = mapper.toDomain(CommentaryFixture.clientResponse());

        assertEquals(CommentaryFixture.domain(), result);
    }

    @Test
    void givenBlankTextWhenToDomainThenReturnsNullCommentary() {
        var result = mapper.toDomain(new CommentaryClientResponse(1L, "   "));

        assertNull(result.commentary());
    }

    @Test
    void givenDomainListWhenToResponseThenMapsList() {
        var result = mapper.toResponseList(CommentaryFixture.domainList());

        assertEquals(CommentaryFixture.responseList(), result);
    }
}
