package com.kantin.app.function;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class upDelData {
    public void updateData(MongoDatabase db) {
        try {
            MongoCollection<Document> collection = db.getCollection("user");

            Document found = collection.find(new Document("username", "beliau")).first();

            if (found != null) {
                System.out.println("Found user: " + found.toJson());

                Document updatedValue = new Document("username", "Wonton");
                Document updateOperation = new Document("$set", updatedValue);

                collection.updateOne(found, updateOperation);
                System.out.println("Update berhasil!");
            } else {
                System.out.println("Dokumen tidak ditemukan.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteData(MongoDatabase db) {
        try {
            MongoCollection<Document> collection = db.getCollection("user");

            Document deleteDoc = new Document("username", "Wonton");

            collection.deleteOne(deleteDoc);
            System.out.println("Data berhasil dihapus!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
