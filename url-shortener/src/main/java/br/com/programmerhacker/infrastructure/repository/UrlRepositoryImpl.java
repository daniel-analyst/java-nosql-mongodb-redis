package br.com.programmerhacker.infrastructure.repository;

import br.com.programmerhacker.domain.model.Url;
import br.com.programmerhacker.domain.repository.UrlRepository;
import br.com.programmerhacker.infrastructure.document.UrlDocument;
import io.quarkus.mongodb.panache.reactive.ReactivePanacheMongoRepository;
import io.quarkus.panache.common.Sort;
import io.quarkus.redis.datasource.ReactiveRedisDataSource;
import io.quarkus.redis.datasource.value.ReactiveValueCommands;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;

import java.util.List;

@Slf4j
@ApplicationScoped
public class UrlRepositoryImpl implements UrlRepository, ReactivePanacheMongoRepository<UrlDocument> {

    @Inject
    private ReactiveRedisDataSource reactiveRedisDataSource;

    private ReactiveValueCommands<String, String> getReactiveValueCommands() {
        return this.reactiveRedisDataSource.value(String.class, String.class);
    }

    @Override
    public Uni<Void> delete(String id) {
        return this.find("_id", new ObjectId(id)).firstResult()
                .chain((UrlDocument urlDocument) ->
                        delete(urlDocument).chain(() ->
                                this.getReactiveValueCommands().getdel(urlDocument.getCode())
                        ).replaceWithVoid()
                );
    }

    @Override
    public Uni<List<Url>> listAllUrl() {
        return this.listAll(Sort.descending("id")).map((List<UrlDocument> urlDocumentList) ->
                        urlDocumentList.stream().map(UrlDocument::toDomain).toList());
    }

    @Override
    public Uni<Url> updateStatus(String id) {
        return this.find("_id", new ObjectId(id)).firstResult()
                .chain((UrlDocument urlDocument) -> {
                    urlDocument.setActive(!urlDocument.isActive());
                    Uni<Void> redisUni = urlDocument.isActive()
                            ? this.getReactiveValueCommands().setGet(urlDocument.getCode(), urlDocument.getUrl()).replaceWithVoid()
                            : this.getReactiveValueCommands().getdel(urlDocument.getCode()).replaceWithVoid();
                    return redisUni.chain(() ->
                            update(urlDocument).map((UrlDocument value) -> urlDocument.toDomain())
                    );
                });
    }

    @Override
    public Uni<Url> findUrlCache(String code) {
        return this.getReactiveValueCommands().get(code).onItem().transform(
                (String value) -> {
                    if (value == null) {
                        return null;
                    }

                    Url url = new Url();
                    url.setUrl(value);
                    url.setCode(code);
                    url.setActive(true);

                    return url;
                }
        );
    }

    @Override
    public Uni<Void> create(Url url) {
        UrlDocument urlDocument = UrlDocument.fromDomain(url);
        return this.persist(urlDocument).chain(() ->
                this.getReactiveValueCommands().setGet(url.getCode(), url.getUrl())
        ).replaceWithVoid();
    }
}
