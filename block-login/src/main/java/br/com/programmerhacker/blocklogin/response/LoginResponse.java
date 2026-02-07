package br.com.programmerhacker.blocklogin.response;

import com.fasterxml.jackson.annotation.JsonIgnore;

public record LoginResponse(
        @JsonIgnore
        boolean success,
        String mensagem) {
}
