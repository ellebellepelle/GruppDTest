package se.iths;

import com.mongodb.client.MongoClient;
import org.bson.Document;

public class Main {
    static void main() {

        try (MongoClient client = MongoConnection.connect()) {

            var database = client.getDatabase("GruppDTest");
            var collection = database.getCollection("documents");

            database.runCommand(new Document("ping", 1));

            System.out.println("Ansluten till MongoDB!");
            System.out.println("Databas: " + database.getName());
            System.out.println("Antal dokument: " + collection.countDocuments());
        }
    }
}