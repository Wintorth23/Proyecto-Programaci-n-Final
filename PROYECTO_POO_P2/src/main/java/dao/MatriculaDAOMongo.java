/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import database.MongoConexion;
import model.Asignatura;
import model.Estudiante;
import model.Matricula;
import org.bson.Document;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MatriculaDAOMongo implements MatriculaDAO {
    private MongoCollection<Document> collection;
    
    public MatriculaDAOMongo() {
        MongoDatabase db = MongoConexion.getInstancia().getDatabase();
        collection = db.getCollection("matriculas");
    }
    @Override
    public void insertar(Matricula m) {
        Document doc = new Document("id", m.getId())  
                .append("estudianteId", m.getEstudiante().getId())
                .append("asignaturaId", m.getAsignatura().getId());  
        collection.insertOne(doc);
    }
    
    @Override
    public List<Matricula> listar() {
        List<Matricula> lista = new ArrayList<>();
        for (Document d : collection.find()) {
            Matricula m = new Matricula();
            m.setId(d.getString("id"));  
            m.setFecha(d.getDate("fecha"));
            String estudianteId = d.getString("estudianteId");
            if (estudianteId != null) {
                Estudiante est = new Estudiante();
                est.setId(estudianteId);
                m.setEstudiante(est);
            }
            String asignaturaId = d.getString("asignaturaId");
            if (asignaturaId != null) {
                Asignatura asig = new Asignatura();
                asig.setId(asignaturaId);
                m.setAsignatura(asig);
            }
            lista.add(m);
        }
        return lista;
    }
    
    @Override
    public List<Matricula> listarPorEstudiante(String estudianteId) {
        List<Matricula> lista = new ArrayList<>();
        for (Document doc : collection.find(new Document("estudianteId", estudianteId))) {
            Matricula m = new Matricula();
            m.setId(doc.getString("id"));  
            m.setFecha(doc.getDate("fecha"));
            Estudiante est = new Estudiante();
            est.setId(estudianteId);
            m.setEstudiante(est);
            String asignaturaId = doc.getString("asignaturaId");
            if (asignaturaId != null) {
                Asignatura asig = new Asignatura();
                asig.setId(asignaturaId);
                m.setAsignatura(asig);
            }
            lista.add(m);
        }
        return lista;
    }
    
    @Override
    public List<Matricula> listarPorAsignatura(String asignaturaId) {
        List<Matricula> lista = new ArrayList<>();
        for (Document doc : collection.find(new Document("asignaturaId", asignaturaId))) {
            Matricula m = new Matricula();
            m.setId(doc.getString("id"));  // ✅ Cambié a "id"
            m.setFecha(doc.getDate("fecha"));
            String estudianteId = doc.getString("estudianteId");
            if (estudianteId != null) {
                Estudiante est = new Estudiante();
                est.setId(estudianteId);
                m.setEstudiante(est);
            }
            Asignatura asig = new Asignatura();
            asig.setId(asignaturaId);
            m.setAsignatura(asig);
            
            lista.add(m);
        }
        return lista;
    }
}
