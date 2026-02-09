/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.DocenteDAO;
import model.Docente;

import java.util.List;
/**
 *
 * @author user
 */
public class DocenteController {
    
    private DocenteDAO docenteDAO;

    public DocenteController(DocenteDAO docenteDAO){
        this.docenteDAO = docenteDAO;
    }

    public void registrar(String id, String nombre, String cedula,
                          String email, String titulo, String especialidad){

        Docente d = new Docente(id, nombre, cedula, email, titulo, especialidad);
        docenteDAO.insertar(d);
    }

    public List<Docente> listar(){
        return docenteDAO.listar();
    }
    
    public void actualizar(Docente d){
        docenteDAO.actualizar(d);
    }

    public void eliminar(String id){
        docenteDAO.eliminar(id);
    }
}
