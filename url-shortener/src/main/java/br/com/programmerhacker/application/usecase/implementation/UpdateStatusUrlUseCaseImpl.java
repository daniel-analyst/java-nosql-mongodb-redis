package br.com.programmerhacker.application.usecase.implementation;

import br.com.programmerhacker.application.dto.output.DefaultOutputDTO;
import br.com.programmerhacker.application.usecase.interfaces.UpdateStatusUrlUseCase;
import br.com.programmerhacker.domain.model.Url;
import br.com.programmerhacker.domain.repository.UrlRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateStatusUrlUseCaseImpl implements UpdateStatusUrlUseCase {

    @Inject
    private UrlRepository urlRepository;

    @Override
    public Uni<DefaultOutputDTO> execute(String id) {
        return this.urlRepository.updateStatus(id).onItem()
                .transform((Url url) -> new DefaultOutputDTO("Status alterado para " +
                        (url.isActive() ? "Ativado" : "Desativado")));
    }

}
