/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfacesDa;

import Entidad.Libros;
import java.util.List;

/**
 *
 * @author iJeremicc
 */
public interface DAOBooks {
    /*sirve como un contrato o plantilla que define un conjunto de métodos que una clase debe implementar.
    se utiliza para lograr abstracción y flexibilidad en el diseño de sistemas.
   */
    public void registrar(Libros libros) throws Exception;
    public void modificar(Libros libros) throws Exception;
    public void eliminar(int bookId) throws Exception;
    public List<Libros> listar(String title) throws Exception;
    public Libros getBookById(int bookId) throws Exception;
}
