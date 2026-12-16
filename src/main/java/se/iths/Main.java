package se.iths;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;

import com.mongodb.client.MongoClient;
import org.bson.Document;

public class Main {
    static void main() throws IOException {

        try (MongoClient client = MongoConnection.connect()) {

            var database = client.getDatabase("GruppDTest");
            var collection = database.getCollection("documents");

            database.runCommand(new Document("ping", 1));

            System.out.println("Ansluten till MongoDB!");
            System.out.println("Databas: " + database.getName());

            /* Lägger till efter första commiten
            String content = Files.readString(Path.of("documents/Katt.txt"));

            // Skapar ett MongoDB-dokument
            Document document = new Document("filename", "Katt.txt")
                    .append("content", content);

            // Sparar dokumentet i MongoDB
            collection.insertOne(document);
            */

            /* Läser in de andra 2 filenra
            String[] filenames = {"Hund.txt", "Jaguar.txt"};

            for (String filename : filenames) {

                String content = Files.readString(Path.of("documents", filename));

                Document document = new Document("filename", filename)
                        .append("content", content);

                collection.insertOne(document);
            }
            */

            System.out.println("Antal dokument: " + collection.countDocuments());

            SearchService searchService = new SearchService();

            searchService.createTextIndex(collection);
            System.out.println("Textindex är redo!");

            // searchService.fullTextSearch(collection, "hundar");
            Scanner sc = new Scanner(System.in);
            System.out.println("Vad vill du söka efter?");
            String query = sc.nextLine();
            searchService.fullTextSearch(collection, query);
        }
    }
}