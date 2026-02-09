/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.MatriculaDAO;
import exception.DatosInvalidosException;
import model.Matricula;

import java.util.List;
import model.Asignatura;
import model.Estudiante;
/**
 *
 * @author user
 */
public class MatriculaController {
    
     private MatriculaDAO matriculaDAO;
     
    public MatriculaController(MatriculaDAO matriculaDAO){
        this.matriculaDAO = matriculaDAO;
    }

    public void registrar(String id,Estudiante est, Asignatura asig)throws DatosInvalidosException {
        if (id==null || id.isEmpty()){
            throw new DatosInvalidosException("Campos vacíos");
        }
            Matricula m = new Matricula();
            m.setId(id);
            m.setEstudiante(est);     
            m.setAsignatura(asig);
            matriculaDAO.insertar(m);
    }

    public List<Matricula> listar(){
        return matriculaDAO.listar();
    }
    
    public List<Matricula> listarPorAsignatura(String asignaturaId){
    return matriculaDAO.listarPorAsignatura(asignaturaId);
    }
    
}
