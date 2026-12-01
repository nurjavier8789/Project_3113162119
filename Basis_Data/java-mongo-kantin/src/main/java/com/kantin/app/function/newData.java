package com.kantin.app.function;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

public class newData {
    public void insertOneData(MongoClient mc, MongoDatabase db) {
        try {
            MongoCollection<Document> collection = db.getCollection("user");

            Document doc = new Document("username", "beliau");
            collection.insertOne(doc);
            System.out.println("Insert dokumen sukses!");

            System.out.println("\n--- Daftar Database Terbaru ---");
            MongoCursor<String> dbCursor = mc.listDatabaseNames().iterator();
            while (dbCursor.hasNext()) {
                System.out.println("- " + dbCursor.next());
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void insertManyData(MongoClient mc, MongoDatabase db) {
        try {
            MongoCollection<Document> collection = db.getCollection("user");

            Document doc1 = new Document("id_user", "Joko")
                    .append("password", "xixi321")
                    .append("role", "siswa");

            Document doc2 = new Document("id_user", "budi")
                    .append("password", "xixi321")
                    .append("role", "siswa");

            Document doc3 = new Document("id_user", "wijaya")
                    .append("password", "xixi321")
                    .append("role", "stan");

            List<Document> documentList = new ArrayList<>();
            documentList.add(doc1);
            documentList.add(doc2);
            documentList.add(doc3);

            collection.insertMany(documentList);
            System.out.println("Inserting documents (insertMany) telah berhasil!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
