package se.iths;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class MongoConnection {

    private static final String URI = "mongodb://localhost:27017";

    public static MongoClient connect() {
        return MongoClients.create(URI);
    }
}