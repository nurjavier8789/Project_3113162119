package com.kantin.app.function;

import com.kantin.app.secret;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class conn {
    public MongoClient newConn() {
        secret sct = new secret();
        
        try {
            MongoClient mongoClient = MongoClients.create(sct.authUri);
            return mongoClient;
        } catch (Exception e) {
            System.out.println("Error.");
        }
        return null;
    }
}
