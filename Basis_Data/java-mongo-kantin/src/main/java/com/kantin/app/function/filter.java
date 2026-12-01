package com.kantin.app.function;

import java.util.Arrays;
import java.util.function.Consumer;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Filters;

public class filter {
    public void aggregation(MongoDatabase db) {
        try {
            MongoCollection<Document> collection = db.getCollection("menu");

            Consumer<Document> printConsumer = document -> System.out.println(document.toJson());

            System.out.println("--- Hasil Agregasi: harga > 5000 ---");
            collection.aggregate(
                Arrays.asList(
                    Aggregates.match(Filters.gt("harga", 5000)),
                    Aggregates.group(
                        "$kategori",
                        Accumulators.sum("total_harga", "$harga"),
                        Accumulators.avg("rata_rata_harga", "$harga"),
                        Accumulators.sum("jumlah_menu", 1)
                    )
                )
            ).forEach(printConsumer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
