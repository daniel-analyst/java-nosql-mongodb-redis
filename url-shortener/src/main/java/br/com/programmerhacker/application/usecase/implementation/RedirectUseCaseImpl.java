package br.com.programmerhacker.application.usecase.implementation;

import br.com.programmerhacker.application.usecase.interfaces.RedirectUrlUseCase;
import br.com.programmerhacker.domain.model.Url;
import br.com.programmerhacker.domain.repository.UrlRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

@ApplicationScoped
public class RedirectUseCaseImpl implements RedirectUrlUseCase {

    @Inject
    private UrlRepository urlRepository;

    @Override
    public Uni<String> execute(String code) {
        return this.urlRepository.findUrlCache(code)
                .onItem().ifNull().failWith(new WebApplicationException(404))
                .chain((Url url) -> Uni.createFrom().item(url.getUrl()));
    }

}
