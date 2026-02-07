package br.com.programmerhacker.infrastructure.document;


import br.com.programmerhacker.domain.model.Url;
import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.reactive.ReactivePanacheMongoEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

@Data
@NoArgsConstructor
@AllArgsConstructor
@MongoEntity(collection = "url")
public class UrlDocument extends ReactivePanacheMongoEntity {

    @BsonProperty("code")
    private String code;

    @BsonProperty("url")
    private String url;

    @BsonProperty("active")
    private boolean active;

    public static UrlDocument fromDomain(Url url) {
        UrlDocument urlDocument = new UrlDocument();
        if (url.getId() != null) {
            urlDocument.id = new ObjectId(url.getId());
        }
        urlDocument.setCode(url.getCode());
        urlDocument.setUrl(url.getUrl());
        urlDocument.setActive(url.isActive());

        return urlDocument;
    }

    public Url toDomain() {
        return new Url(
                this.id.toHexString(),
                this.code,
                this.url,
                this.active
        );
    }
}
