package com.kantin.app;

import com.kantin.app.function.*;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;

public class App {
    public static void main(String[] args) {
        conn con = new conn();
        // newData insert = new newData();
        // displayData dD = new displayData();
        // filter fl = new filter();
        upDelData uDD = new upDelData();

        MongoClient mongoConn = con.newConn();

        if (mongoConn != null) {
            MongoDatabase db = mongoConn.getDatabase("kantin_db");
            System.out.println("Current DB: " + db.getName());

            uDD.deleteData(db);
        }
    }
}
