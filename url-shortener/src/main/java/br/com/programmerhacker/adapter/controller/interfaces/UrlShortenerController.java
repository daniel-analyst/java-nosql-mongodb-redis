package br.com.programmerhacker.adapter.controller.interfaces;

import br.com.programmerhacker.adapter.dto.request.CreateRequestDTO;
import br.com.programmerhacker.adapter.dto.response.DefaultResponseDTO;
import br.com.programmerhacker.adapter.dto.response.UrlResponseDTO;
import io.smallrye.mutiny.Uni;
import org.jboss.resteasy.reactive.RestResponse;

import java.util.List;

public interface UrlShortenerController {

    Uni<RestResponse<DefaultResponseDTO>> create(CreateRequestDTO createRequestDTO);
    Uni<RestResponse<Object>> redirect(String code);
    Uni<RestResponse<DefaultResponseDTO>> updateStatus(String id);
    Uni<RestResponse<Void>> delete(String code);
    Uni<RestResponse<List<UrlResponseDTO>>> listAll();
}
