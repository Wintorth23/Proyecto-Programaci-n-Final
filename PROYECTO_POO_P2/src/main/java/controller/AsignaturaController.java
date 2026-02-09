/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.AsignaturaDAO;
import model.Asignatura;
import model.Docente;

import java.util.List;
/**
 *
 * @author user
 */
public class AsignaturaController {
    
    private AsignaturaDAO asignaturaDAO;


    public AsignaturaController(AsignaturaDAO asignaturaDAO){
        this.asignaturaDAO = asignaturaDAO;
    }

    public void registrar(String id,String nombre,int creditos,Docente docente){

        Asignatura a= new Asignatura(id,nombre,creditos,docente);
        asignaturaDAO.insertar(a);
    }

    public List<Asignatura> listar(){
        return asignaturaDAO.listar();
    }
    
    public void actualizar(Asignatura a){
        asignaturaDAO.actualizar(a);
    }

    public void eliminar(String id){
        asignaturaDAO.eliminar(id);
    }
    

}
