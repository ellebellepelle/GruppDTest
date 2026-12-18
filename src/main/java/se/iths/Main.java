package se.iths;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;
import redis.clients.jedis.Jedis;

import com.mongodb.client.MongoClient;
import org.bson.Document;

public class Main {
    static void main() throws IOException {

        /*
        try (Jedis jedis = RedisConnection.connect()) {
            System.out.println("Redis svarar: " + jedis.ping());

            CacheService cacheService = new CacheService(jedis);

            cacheService.save("test:hund", "Hundar är djur");

            String result = cacheService.get("test:hund");

            System.out.println(result);
        }
         */

        try (MongoClient client = MongoConnection.connect();
            Jedis jedis = RedisConnection.connect()) {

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
            CacheService cacheService = new CacheService(jedis);

            searchService.createTextIndex(collection);
            System.out.println("Textindex är redo!");

            // searchService.fullTextSearch(collection, "hundar");
            Scanner sc = new Scanner(System.in);
            System.out.println("Vad vill du söka efter?");
            String query = sc.nextLine();
            String cacheKey = "gruppdtest:fulltest:" + query;
            String searchResult = cacheService.get(cacheKey);
            if (searchResult != null) {
                System.out.println("Resultatet från Redis (cache hit)");
            } else {
                searchResult = searchService.fullTextSearch(collection, query);
                cacheService.save(cacheKey, searchResult);
                System.out.println("Resultatet från MongoDB (cache miss)");
            }
            System.out.println(searchResult);
        }
    }
}