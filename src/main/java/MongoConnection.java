import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class MongoConnection {
    private static MongoClient mongoClient;
    private static MongoDatabase mongoDatabase;

    public static void main(String[] args) {
        System.out.println("Connecting To MongoDB");
        connection();

        System.out.println("Connecting To MongoDB");
        insertOne();

        System.out.println("Connecting To MongoDB");
        insertMany();

        System.out.println("Specific one");
        specificOne("name", "Hi");

        System.out.println("Connecting To MongoDB");
        update();

        System.out.println("Connecting To MongoDB");
        delete("name", "Hello");

        System.out.println("Connecting To MongoDB");
        findAll();

    }

    // Connection Java To MongoDB
    public static void connection() {
        mongoClient = MongoClients.create("mongodb://localhost:27017");
        mongoDatabase = mongoClient.getDatabase("Demo");
        System.out.println(mongoDatabase.getName());
    }
    //Insert One Document to MongoDB

    public static void insertOne() {
        MongoCollection<Document> collection = mongoDatabase.getCollection("student");
        Document document = new Document("name", "honey").append("age", 27).append("Gender", 'm');
        collection.insertOne(document);
        System.out.println("Documents Inserted");
        mongoClient.close();
    }

    //Insert Many Document to MongoDB

    public static void insertMany() {
        MongoCollection<Document> collection = mongoDatabase.getCollection("student");
        List<Document> list = new ArrayList<>();
        list.add(new Document(new Document("name", "Cherry").append("age", 20).append("Gender", 'm')));
        list.add(new Document(new Document("name", "Sra").append("age", 22).append("Gender", 'f')));
        collection.insertMany(list);
        System.out.println("Documents Inserted");
        mongoClient.close();
    }

    // Find All Documents in the particular Collection(table)
    public static void findAll() {
        MongoCollection<Document> collection = mongoDatabase.getCollection("student");
        for (Document d : collection.find()) {
            System.out.println(d.toJson());
        }
    }
    // Find Specific one using Document and filed(row & column) in the particular Collection(table)

    public static void specificOne(String key, String value) {
        MongoCollection<Document> collection = mongoDatabase.getCollection("student");
        Document document = new Document(key, value);
        for (Document d : collection.find(document)) {
            System.out.println(d.toJson());
        }
    }

    // Update Specific one using Document and filed(row & column) in the particular Collection(table)
    public static void update() {
        MongoCollection<Document> collection = mongoDatabase.getCollection("student");
        Document find = new Document("name", "Hi");
        Document update = new Document("$set", new Document("age", 26));
        collection.updateOne(find, update);
        System.out.println("Document Update Success");
    }

    // Delete Specific one using Document and filed(row & column) in the particular Collection(table)

    public static void delete(String key, String value) {
        MongoCollection<Document> collection = mongoDatabase.getCollection("student");
        Document delete = new Document(key, value);
        collection.deleteOne(delete);
        System.out.println("Delete Success");
    }
}
