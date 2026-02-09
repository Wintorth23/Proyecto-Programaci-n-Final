/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.EstudianteDAO;
import exception.DatosInvalidosException;
import model.Estudiante;

import java.util.List;
/**
 *
 * @author user
 */
public class EstudianteController {
    
    private EstudianteDAO estudianteDAO;

    public EstudianteController(EstudianteDAO estudianteDAO){
        this.estudianteDAO = estudianteDAO;
    }

    public void registrar(String id, String nombre, String cedula,
                          String email, String carrera, int semestre)throws DatosInvalidosException{
        if (nombre.isEmpty() || cedula.isEmpty()){
            throw new DatosInvalidosException("Campos vacíos");
        }
        Estudiante e = new Estudiante(id, nombre, cedula, email, carrera, semestre);
        estudianteDAO.insertar(e);
    }

    public void actualizar(Estudiante e){
        estudianteDAO.actualizar(e);
    }

    public void eliminar(String id){
        estudianteDAO.eliminar(id);
    }
    
    public List<Estudiante> listar(){
        return estudianteDAO.listar();
    }
    
}
