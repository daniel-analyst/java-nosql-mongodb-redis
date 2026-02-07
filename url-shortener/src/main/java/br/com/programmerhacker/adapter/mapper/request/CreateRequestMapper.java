package br.com.programmerhacker.adapter.mapper.request;

import br.com.programmerhacker.adapter.dto.request.CreateRequestDTO;
import br.com.programmerhacker.application.dto.input.CreateInputDTO;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreateRequestMapper {

    public static CreateInputDTO toInput(CreateRequestDTO createRequestDTO) {
        return new CreateInputDTO(createRequestDTO.url());
    }
}
