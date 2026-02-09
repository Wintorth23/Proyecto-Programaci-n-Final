/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
/**
 *
 * @author user
 */
public class MongoConexion {
    private static MongoConexion instancia;
    private MongoDatabase database;

    private MongoConexion() {
        MongoClient client = MongoClients.create("mongodb://localhost:27017");
        database = client.getDatabase("gestion_academica");
    }

    public static MongoConexion getInstancia() {
        if (instancia == null) {
            instancia = new MongoConexion();
        }
        return instancia;
    }

    public MongoDatabase getDatabase() {
        return database;
    }
}
