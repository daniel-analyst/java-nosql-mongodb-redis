package br.com.programmerhacker.application.usecase.implementation;

import br.com.programmerhacker.application.dto.input.CreateInputDTO;
import br.com.programmerhacker.application.dto.output.DefaultOutputDTO;
import br.com.programmerhacker.application.usecase.interfaces.CreateUrlUseCase;
import br.com.programmerhacker.domain.model.Url;
import br.com.programmerhacker.domain.repository.UrlRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CreateUrlUseCaseImpl implements CreateUrlUseCase {

    @Inject
    private UrlRepository urlRepository;

    @Override
    public Uni<DefaultOutputDTO> execute(CreateInputDTO createInputDTO) {
        Url url = new Url();
        url.setUrl(createInputDTO.url());
        url.setCode(String.valueOf(System.currentTimeMillis()));
        url.setActive(true);

        return this.urlRepository.create(url).onItem()
                .transform((Void v) -> new DefaultOutputDTO("Código criado: " + url.getCode()));
    }

}
