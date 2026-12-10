package com.valdirsantos714.bff.comentarios.fixture;

import com.valdirsantos714.bff.comentarios.api.response.CommentaryResponse;
import com.valdirsantos714.bff.comentarios.client.dto.CommentaryClientResponse;
import com.valdirsantos714.bff.comentarios.domain.model.Commentary;

import java.util.List;

public final class CommentaryFixture {

    public static final String BOOK = "John";
    public static final Integer CHAPTER = 3;
    public static final String AUTHOR = "Author";

    private CommentaryFixture() {
    }

    public static CommentaryClientResponse clientResponse() {
        return new CommentaryClientResponse(1L, "  Commentary  ");
    }

    public static List<CommentaryClientResponse> clientResponseList() {
        return List.of(clientResponse());
    }

    public static Commentary domain() {
        return new Commentary(1L, "Commentary");
    }

    public static List<Commentary> domainList() {
        return List.of(domain());
    }

    public static CommentaryResponse response() {
        return new CommentaryResponse(1L, "Commentary");
    }

    public static List<CommentaryResponse> responseList() {
        return List.of(response());
    }
}
