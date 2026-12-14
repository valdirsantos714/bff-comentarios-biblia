package com.valdirsantos714.bff.comentarios.client;

import com.valdirsantos714.bff.comentarios.client.dto.CommentaryClientResponse;
import com.valdirsantos714.bff.comentarios.feign.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "${clients.srv-comentarios.name}",
        url = "${clients.srv-comentarios.url}",
        configuration = FeignConfig.class
)
public interface CommentaryClient {

    @GetMapping("/srv-comentarios-biblia/api/commentaries")
    List<CommentaryClientResponse> getCommentaries(
            @RequestParam("book") String book,
            @RequestParam("chapter") Integer chapter,
            @RequestParam(value = "author", required = false) String author
    );
}
