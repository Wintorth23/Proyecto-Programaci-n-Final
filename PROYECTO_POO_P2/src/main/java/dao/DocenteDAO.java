/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;
import model.Docente;
import java.util.List;
/**
 *
 * @author user
 */
public interface DocenteDAO {
    void insertar(Docente docente);
    List<Docente> listar();
    void actualizar(Docente docente);
    void eliminar(String id);

}
