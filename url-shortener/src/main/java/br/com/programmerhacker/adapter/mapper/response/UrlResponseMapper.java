package br.com.programmerhacker.adapter.mapper.response;

import br.com.programmerhacker.adapter.dto.response.UrlResponseDTO;
import br.com.programmerhacker.application.dto.output.UrlOutputDTO;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UrlResponseMapper {

    public static UrlResponseDTO fromOutput(UrlOutputDTO urlOutputDTO) {
        return new UrlResponseDTO(urlOutputDTO.id(), urlOutputDTO.code(), urlOutputDTO.url(), urlOutputDTO.active());
    }
}
