/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfacesDa;

import Entidad.Libros;
import Entidad.Prestamos;
import Entidad.Usuario;
import java.util.List;

/**
 *
 * @author iJeremicc
 */
public interface DAOLendings {
    /*sirve como un contrato o plantilla que define un conjunto de métodos que una clase debe implementar.
    se utiliza para lograr abstracción y flexibilidad en el diseño de sistemas.
   */
    public void registrar(Prestamos prestamos) throws Exception;
    public void modificar(Prestamos prestamos) throws Exception;
    public Prestamos getLending(Usuario usuario, Libros libros) throws Exception;
    // public void eliminar(Lendings user) throws Exception;
    public List<Prestamos> listar() throws Exception;
}
