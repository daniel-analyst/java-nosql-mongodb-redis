package br.com.programmerhacker.blocklogin.repository;

import br.com.programmerhacker.blocklogin.document.UserDocument;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<UserDocument, ObjectId> {

    UserDocument findByEmail(String email);
}
