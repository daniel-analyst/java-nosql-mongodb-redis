package br.com.programmerhacker.adapter.dto.response;

import org.bson.types.ObjectId;

public record UrlResponseDTO(ObjectId id, String code, String url, boolean active) {
}
