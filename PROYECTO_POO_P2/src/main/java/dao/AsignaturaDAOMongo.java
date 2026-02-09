/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import database.MongoConexion;
import model.Asignatura;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;
import model.Docente;
/**
 *
 * @author user
 */
public class AsignaturaDAOMongo implements AsignaturaDAO {
    
    private MongoCollection<Document> collection;

    public AsignaturaDAOMongo() {
        MongoDatabase db = MongoConexion.getInstancia().getDatabase();
        collection = db.getCollection("asignaturas");
    }

    @Override
    public void insertar(Asignatura a){

    Document doc = new Document("id", a.getId())
                    .append("docenteId", a.getDocente().getId())
                    .append("nombre", a.getNombre())
                    .append("creditos", a.getCreditos());

        collection.insertOne(doc);
    }
    
    @Override
    public List<Asignatura> listar() {
        List<Asignatura> lista = new ArrayList<>();
        for (Document doc : collection.find()) {
            Asignatura a = new Asignatura();
                a.setId(doc.getString("id"));
                a.setNombre(doc.getString("nombre"));
                a.setCreditos(doc.getInteger("creditos"));
                String docenteId = doc.getString("docenteId");
        
        if (docenteId != null) {
            Docente d = new Docente(); 
            d.setId(docenteId);
            a.setDocente(d);
        }
                lista.add(a);
                
        }   
        return lista;
    }
    
    @Override
    public void actualizar(Asignatura a) {
    Document filtro = new Document("id", a.getId());
    Document datos = new Document("$set",
            new Document("nombre", a.getNombre())
            .append("creditos", a.getCreditos())
        );
        collection.updateOne(filtro, datos);
    }

    @Override
    public void eliminar(String id) {
    collection.deleteOne(new Document("id", id));
    }
    
    public List<Asignatura> listarPorDocente(String docenteId){
        List<Asignatura> lista = new ArrayList<>();
        for(Document d : collection.find(new Document("docenteId",docenteId))){
            Asignatura a = new Asignatura();
            a.setId(d.getString("id"));
            a.setNombre(d.getString("nombre"));
            lista.add(a);
        }
            return lista;
        }


}
