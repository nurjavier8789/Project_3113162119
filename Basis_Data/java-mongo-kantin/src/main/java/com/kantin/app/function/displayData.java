package com.kantin.app.function;

import org.bson.Document;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

public class displayData {
    public void findData(MongoDatabase db) {
        try {
            MongoCollection<Document> collection = db.getCollection("user");
            FindIterable<Document> iterDoc = collection.find();

            MongoCursor<Document> it = iterDoc.iterator();

            System.out.println("--- Daftar Dokumen di Collection " + collection.getNamespace() + " ---");
            while (it.hasNext()) {
                Document doc = it.next();
                System.out.println("Username: " + doc.getString("username"));
                System.out.println("Detail JSON: " + doc.toJson());
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
