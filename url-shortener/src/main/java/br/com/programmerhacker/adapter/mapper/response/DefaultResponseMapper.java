package br.com.programmerhacker.adapter.mapper.response;

import br.com.programmerhacker.adapter.dto.response.DefaultResponseDTO;
import br.com.programmerhacker.application.dto.output.DefaultOutputDTO;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DefaultResponseMapper {

    public static DefaultResponseDTO fromOutput(DefaultOutputDTO defaultOutputDTO) {
        return new DefaultResponseDTO(defaultOutputDTO.message());
    }
}
