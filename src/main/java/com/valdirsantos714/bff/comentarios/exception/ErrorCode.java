package com.valdirsantos714.bff.comentarios.exception;

public enum ErrorCode {
    BFF_COMENTARIOS_001("Recurso não informado"),
    BFF_COMENTARIOS_002("Recurso não encontrado"),
    BFF_COMENTARIOS_003("Requisição inválida"),
    BFF_COMENTARIOS_004("Serviço externo indisponível"),
    BFF_COMENTARIOS_005("Erro interno do servidor"),
    BFF_COMENTARIOS_006("Falha na integração com o serviço de comentários"),
    BFF_COMENTARIOS_007("Nenhum comentário encontrado para os parâmetros fornecidos");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
