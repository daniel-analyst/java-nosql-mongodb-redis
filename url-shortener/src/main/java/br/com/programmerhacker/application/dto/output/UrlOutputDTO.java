package br.com.programmerhacker.application.dto.output;

import org.bson.types.ObjectId;

public record UrlOutputDTO(ObjectId id, String code, String url, boolean active) {
}
