/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import database.MongoConexion;
import model.Docente;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class DocenteDAOMongo implements DocenteDAO {
    private MongoCollection<Document> collection;
    
    public DocenteDAOMongo() {
        MongoDatabase db = MongoConexion.getInstancia().getDatabase();
        collection = db.getCollection("docentes");
    }
    
    @Override
    public void insertar(Docente d) {
        Document doc = new Document("id", d.getId())  
                .append("nombre", d.getNombre())
                .append("cedula", d.getCedula())
                .append("email", d.getEmail())
                .append("titulo", d.getTitulo())
                .append("especialidad", d.getEspecialidad());
        collection.insertOne(doc);
    }
    
    @Override
    public List<Docente> listar() {
        List<Docente> lista = new ArrayList<>();
        for (Document doc : collection.find()) {
            Docente d = new Docente(
                    doc.getString("id"),  
                    doc.getString("nombre"),
                    doc.getString("cedula"),
                    doc.getString("email"),
                    doc.getString("titulo"),
                    doc.getString("especialidad")
            );
            lista.add(d);
        }
        return lista;
    }
    
    @Override
    public void actualizar(Docente d) {
        Document filtro = new Document("id", d.getId());  
        Document datos = new Document("$set",
                new Document("nombre", d.getNombre())
                .append("cedula", d.getCedula())
                .append("email", d.getEmail())
                .append("titulo", d.getTitulo())
                .append("especialidad", d.getEspecialidad())
        );
        collection.updateOne(filtro, datos);
    }
    
    @Override
    public void eliminar(String id) {
        collection.deleteOne(new Document("id", id));  
    }
}
