package com.valdirsantos714.bff.comentarios.client;

import com.valdirsantos714.bff.comentarios.client.dto.CommentaryClientResponse;
import com.valdirsantos714.bff.comentarios.feign.config.FeignConfig;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommentaryClientTest {

    @Test
    void givenCommentaryClientWhenAnnotatedThenUsesExpectedFeignConfiguration() {
        FeignClient annotation = CommentaryClient.class.getAnnotation(FeignClient.class);

        assertEquals("${clients.srv-comentarios.name}", annotation.name());
        assertEquals("${clients.srv-comentarios.url}", annotation.url());
        assertArrayEquals(new Class[]{FeignConfig.class}, annotation.configuration());
    }

    @Test
    void givenGetCommentariesMethodWhenConfiguredThenUsesExpectedHttpContract() throws NoSuchMethodException {
        Method method = CommentaryClient.class.getMethod("getCommentaries", String.class, Integer.class, String.class);
        GetMapping getMapping = method.getAnnotation(GetMapping.class);

        assertArrayEquals(
                new String[]{"/srv-comentarios-biblia/api/commentaries"},
                getMapping.value()
        );

        var returnType = (ParameterizedType) method.getGenericReturnType();
        assertEquals(java.util.List.class, returnType.getRawType());
        assertEquals(CommentaryClientResponse.class, returnType.getActualTypeArguments()[0]);
    }

    @Test
    void givenGetCommentariesParametersWhenAnnotatedThenUsesRequiredAndOptionalRequestParams()
            throws NoSuchMethodException {
        Method method = CommentaryClient.class.getMethod("getCommentaries", String.class, Integer.class, String.class);

        RequestParam book = method.getParameters()[0].getAnnotation(RequestParam.class);
        RequestParam chapter = method.getParameters()[1].getAnnotation(RequestParam.class);
        RequestParam author = method.getParameters()[2].getAnnotation(RequestParam.class);

        assertEquals("book", book.value());
        assertTrue(book.required());
        assertEquals("chapter", chapter.value());
        assertTrue(chapter.required());
        assertEquals("author", author.value());
        assertFalse(author.required());
    }
}
