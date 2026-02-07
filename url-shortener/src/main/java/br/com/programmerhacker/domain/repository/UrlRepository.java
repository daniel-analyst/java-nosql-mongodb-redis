package br.com.programmerhacker.domain.repository;

import br.com.programmerhacker.domain.model.Url;
import io.smallrye.mutiny.Uni;

import java.util.List;

public interface UrlRepository {

    Uni<Void> create(Url url);
    Uni<Url> findUrlCache(String code);
    Uni<Url> updateStatus(String code);
    Uni<Void> delete(String code);
    Uni<List<Url>> listAllUrl();
}
