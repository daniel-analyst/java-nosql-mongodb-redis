package br.com.programmerhacker.application.usecase.implementation;

import br.com.programmerhacker.application.dto.output.UrlOutputDTO;
import br.com.programmerhacker.application.usecase.interfaces.ListAllUseCase;
import br.com.programmerhacker.domain.model.Url;
import br.com.programmerhacker.domain.repository.UrlRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.bson.types.ObjectId;

import java.util.List;

@ApplicationScoped
public class ListAllUseCaseImpl implements ListAllUseCase {

    @Inject
    private UrlRepository urlRepository;

    @Override
    public Uni<List<UrlOutputDTO>> execute(Void unused) {
        return this.urlRepository.listAllUrl().map((List<Url> urlList) -> urlList.stream().map(
                (Url url) -> new UrlOutputDTO(new ObjectId(url.getId()), url.getCode(), url.getUrl(), url.isActive())
        ).toList());
    }

}
