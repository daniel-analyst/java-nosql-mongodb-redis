package br.com.programmerhacker.dao;

import br.com.programmerhacker.config.MongoDBConfig;
import br.com.programmerhacker.model.ContatoModel;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    private final ContatoCacheDAO contatoCacheDAO;

    public ContatoDAO() {
        this.contatoCacheDAO = new ContatoCacheDAO();
    }

    public void cadastrar(ContatoModel contatoModel) {
        Document document = new Document();
        document.append("nome", contatoModel.getNome());
        document.append("telefone", contatoModel.getTelefone());
        document.append("email", contatoModel.getEmail());

        if (contatoModel.getId() != null) {
            MongoDBConfig.getCollectionContato().replaceOne(new Document("_id", contatoModel.getId()), document);
        } else {
            MongoDBConfig.getCollectionContato().insertOne(document);
            contatoModel.setId(document.getObjectId("_id"));
        }
    }

    public ContatoModel filtrarPorId(ObjectId objectId) {
        Document document = MongoDBConfig.getCollectionContato().find(new Document("_id", objectId)).first();
        return document != null ? this.documentParaContatoModel(document) : null;
    }

    public List<ContatoModel> listarTodos() {
        List<ContatoModel> contatos = new ArrayList<>();
        MongoDBConfig.getCollectionContato().find().forEach((Document document) ->
                contatos.add(this.documentParaContatoModel(document)));
        return contatos;
    }

    public void deletarPorId(ObjectId objectId) {
        if (MongoDBConfig.getCollectionContato().deleteOne(new Document("_id", objectId)).getDeletedCount() > 0) {
            this.contatoCacheDAO.deletarPorId(objectId.toHexString());
        }
    }

    private ContatoModel documentParaContatoModel(Document document) {
        ContatoModel contatoModel = new ContatoModel();
        contatoModel.setId(document.getObjectId("_id"));
        contatoModel.setNome(document.getString("nome"));
        contatoModel.setTelefone(document.getString("telefone"));
        contatoModel.setEmail(document.getString("email"));
        return contatoModel;
    }

}
