/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;
import model.Asignatura;
import java.util.List;

/**
 *
 * @author user
 */
public interface AsignaturaDAO {
    
    void insertar(Asignatura asignatura);
    List<Asignatura> listar();
    void actualizar(Asignatura asignatura);
    void eliminar(String id);
    List<Asignatura> listarPorDocente(String docenteId);
}
