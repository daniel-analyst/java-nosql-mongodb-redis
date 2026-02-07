package br.com.programmerhacker.application.usecase.implementation;

import br.com.programmerhacker.application.usecase.interfaces.DeleteUrlUseCase;
import br.com.programmerhacker.domain.repository.UrlRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteUrlUseCaseImpl implements DeleteUrlUseCase {

    @Inject
    private UrlRepository urlRepository;

    @Override
    public Uni<Void> execute(String code) {
        return this.urlRepository.delete(code);
    }

}
