/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import database.MongoConexion;
import model.Estudiante;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAOMongo implements EstudianteDAO {
    private MongoCollection<Document> collection;
    
    public EstudianteDAOMongo() {
        MongoDatabase db = MongoConexion.getInstancia().getDatabase();
        collection = db.getCollection("estudiantes");
    }
    
    @Override
    public void insertar(Estudiante e) {
        Document doc = new Document("id", e.getId())  
                .append("nombre", e.getNombre())
                .append("cedula", e.getCedula())
                .append("email", e.getEmail())
                .append("carrera", e.getCarrera())
                .append("semestre", e.getSemestre());
        collection.insertOne(doc);
    }
    
    @Override
    public void actualizar(Estudiante e) {
        Document filtro = new Document("id", e.getId()); 
        Document datos = new Document("$set",
                new Document("nombre", e.getNombre())
                        .append("cedula", e.getCedula())  
                        .append("email", e.getEmail())
                        .append("carrera", e.getCarrera())
                        .append("semestre", e.getSemestre())
        );
        collection.updateOne(filtro, datos);
    }
    
    @Override
    public void eliminar(String id) {
        collection.deleteOne(new Document("id", id));  
    }
    
    @Override
    public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();
        for (Document doc : collection.find()) {
            Estudiante e = new Estudiante(
                    doc.getString("id"), 
                    doc.getString("nombre"),
                    doc.getString("cedula"),
                    doc.getString("email"),
                    doc.getString("carrera"),
                    doc.getInteger("semestre")
            );
            lista.add(e);
        }
        return lista;
    }
}
