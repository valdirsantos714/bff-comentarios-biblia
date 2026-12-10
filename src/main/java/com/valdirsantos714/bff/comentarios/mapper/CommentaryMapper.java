package com.valdirsantos714.bff.comentarios.mapper;

import com.valdirsantos714.bff.comentarios.api.response.CommentaryResponse;
import com.valdirsantos714.bff.comentarios.client.dto.CommentaryClientResponse;
import com.valdirsantos714.bff.comentarios.domain.model.Commentary;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CommentaryMapper {

    @Mapping(target = "commentary", source = "text")
    Commentary toDomain(CommentaryClientResponse source);

    List<Commentary> toDomainList(List<CommentaryClientResponse> sourceList);

    CommentaryResponse toResponse(Commentary commentary);

    List<CommentaryResponse> toResponseList(List<Commentary> commentaries);

    default String map(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        return text.trim();
    }
}
