package br.com.programmerhacker.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDBConfig {

    private static final String HOST = "localhost";
    private static final String PORT = "27017";
    private static final String DATABASE_NAME = "javaenosql";

    private static MongoClient mongoClient;
    private static MongoDatabase database;
    private static MongoCollection<Document> mongoCollection;

    private MongoDBConfig() {}

    private static MongoClient getMongoClient() {
        if (mongoClient == null) {
            mongoClient = MongoClients.create("mongodb://" + HOST + ":" + PORT);
        }

        return mongoClient;
    }

    private static MongoDatabase getDatabase() {
        if (database == null) {
            database = getMongoClient().getDatabase(DATABASE_NAME);
        }

        return database;
    }

    public static MongoCollection<Document> getCollectionContato() {
        return getDatabase().getCollection("contato");
    }

    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            database = null;
        }
    }

}
