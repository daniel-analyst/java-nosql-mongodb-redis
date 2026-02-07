package br.com.programmerhacker.adapter.controller.implementation;

import br.com.programmerhacker.adapter.controller.interfaces.UrlShortenerController;
import br.com.programmerhacker.adapter.dto.request.CreateRequestDTO;
import br.com.programmerhacker.adapter.dto.response.DefaultResponseDTO;
import br.com.programmerhacker.adapter.dto.response.UrlResponseDTO;
import br.com.programmerhacker.adapter.mapper.request.CreateRequestMapper;
import br.com.programmerhacker.adapter.mapper.response.DefaultResponseMapper;
import br.com.programmerhacker.adapter.mapper.response.UrlResponseMapper;
import br.com.programmerhacker.application.dto.output.DefaultOutputDTO;
import br.com.programmerhacker.application.dto.output.UrlOutputDTO;
import br.com.programmerhacker.application.usecase.interfaces.*;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestResponse;

import java.net.URI;
import java.util.List;

@ApplicationScoped
@Path("/url")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UrlShortenerControllerImpl implements UrlShortenerController {

    @Inject
    private CreateUrlUseCase createUrlUseCase;

    @Inject
    private RedirectUrlUseCase redirectUrlUseCase;

    @Inject
    private UpdateStatusUrlUseCase updateStatusUrlUseCase;

    @Inject
    private DeleteUrlUseCase deleteUrlUseCase;

    @Inject
    private ListAllUseCase listAllUseCase;

    @POST
    @Override
    public Uni<RestResponse<DefaultResponseDTO>> create(CreateRequestDTO createRequestDTO) {
        return this.createUrlUseCase.execute(CreateRequestMapper.toInput(createRequestDTO))
                .onItem().transform((DefaultOutputDTO defaultOutputDTO) ->
                    RestResponse.status(RestResponse.Status.CREATED, DefaultResponseMapper.fromOutput(defaultOutputDTO))
                );
    }

    @GET
    @Override
    public Uni<RestResponse<List<UrlResponseDTO>>> listAll() {
        return this.listAllUseCase.execute(null)
                .map((List<UrlOutputDTO> urlOutputDTOList) ->
                                urlOutputDTOList.stream().map(UrlResponseMapper::fromOutput).toList()
                ).onItem().transform((List<UrlResponseDTO> urlResponseDTOList) ->
                        RestResponse.status(RestResponse.Status.OK, urlResponseDTOList)
                );
    }

    @GET
    @Path("/{code}")
    public Uni<RestResponse<Object>> redirect(@PathParam("code") String code) {
        return this.redirectUrlUseCase.execute(code).map((String url) -> RestResponse.seeOther(URI.create(url)))
                .onFailure().recoverWithItem(RestResponse.status(RestResponse.Status.NOT_FOUND));
    }

    @PATCH
    @Path("/{id}")
    public Uni<RestResponse<DefaultResponseDTO>> updateStatus(@PathParam("id") String id) {
        return this.updateStatusUrlUseCase.execute(id).onItem().transform((DefaultOutputDTO defaultOutputDTO) ->
                RestResponse.status(RestResponse.Status.OK, DefaultResponseMapper.fromOutput(defaultOutputDTO))
                );
    }

    @DELETE
    @Path("/{code}")
    public Uni<RestResponse<Void>> delete(@PathParam("code") String code) {
        return this.deleteUrlUseCase.execute(code).replaceWith(() -> RestResponse.status(RestResponse.Status.OK));
    }

}
