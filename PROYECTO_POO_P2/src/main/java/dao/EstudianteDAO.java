/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import model.Estudiante;
import java.util.List;
/**
 *
 * @author user
 */
public interface EstudianteDAO {
    void insertar(Estudiante estudiante);
    void actualizar(Estudiante estudiante);
    void eliminar(String id);
    List<Estudiante> listar();
}
