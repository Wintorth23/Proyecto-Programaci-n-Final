/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;
import model.Matricula;
import java.util.List;
/**
 *
 * @author user
 */
public interface MatriculaDAO {
    void insertar(Matricula matricula);
    List<Matricula> listar();
    List<Matricula> listarPorEstudiante(String estudianteId);
    List<Matricula> listarPorAsignatura(String asignaturaId);

    
}
