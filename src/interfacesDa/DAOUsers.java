/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfacesDa;

import Entidad.Usuario;
import java.util.List;

/**
 *
 * @author iJeremicc
 */
public interface DAOUsers {
    /*sirve como un contrato o plantilla que define un conjunto de métodos que una clase debe implementar.
    se utiliza para lograr abstracción y flexibilidad en el diseño de sistemas.
   */
    public void registrar(Usuario usuario) throws Exception;
    public void modificar(Usuario usuario) throws Exception;
    public void sancionar(Usuario usuario) throws Exception;
    public void eliminar(int userId) throws Exception;
    public List<Usuario> listar(String nombre) throws Exception;
    public Usuario getUserById(int userId) throws Exception;
}
