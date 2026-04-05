/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal_ilib;

import Conexion.Database;
import Entidad.Usuario;
import interfacesDa.DAOUsers;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author iJeremicc
 */
public class DAOUsuarios extends Database implements DAOUsers{

    @Override
    public void registrar(Usuario usuario) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO usuario(nombre, apellidoPaterno , apellidoMaterno , domicilio, telefono) VALUES(?,?,?,?,?);");
            st.setString(1, usuario.getNombre());
            st.setString(2, usuario.getApellidoPaterno());
            st.setString(3, usuario.getApellidoMaterno());
            st.setString(4, usuario.getDomicilio());
            st.setString(5, usuario.getTelefono());
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(Usuario usuario) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("UPDATE usuario SET nombre = ?, apellidoPaterno = ?, apellidoMaterno = ?, domicilio = ?, telefono = ? WHERE id = ?");
            st.setString(1, usuario.getNombre());
            st.setString(2, usuario.getApellidoPaterno());
            st.setString(3, usuario.getApellidoMaterno());
            st.setString(4, usuario.getDomicilio());
            st.setString(5, usuario.getTelefono());
            st.setInt(6, usuario.getIdUsuario());
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void sancionar(Usuario usuario) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("UPDATE usuario SET sanciones = ?, sanc_money = ? WHERE id = ?");
            st.setInt(1, usuario.getSanciones());
            st.setInt(2, usuario.getSanc_money());
            st.setInt(3, usuario.getIdUsuario());
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void eliminar(int userId) throws Exception {
       try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM usuario WHERE id = ?;");
            st.setInt(1, userId);
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public List<Usuario> listar(String nombre) throws Exception {
        List<Usuario> lista = null;
        try {
            this.Conectar();
            String Query = nombre.isEmpty() ? "SELECT * FROM usuario;" : "SELECT * FROM usuario WHERE nombre LIKE '%" + nombre + "%';";
            PreparedStatement st = this.conexion.prepareStatement(Query);
            
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellidoPaterno(rs.getString("apellidoPaterno"));
                usuario.setApellidoMaterno(rs.getString("apellidoMaterno"));
                usuario.setDomicilio(rs.getString("domicilio"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setSanciones(rs.getInt("sanciones"));
                usuario.setSanc_money(rs.getInt("sanc_money"));
                lista.add(usuario);
            }
            rs.close();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return lista;
    }

    @Override
    public Usuario getUserById(int userId) throws Exception {
        Usuario usuario = null;
        
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM usuario WHERE id = ? LIMIT 1;");
            st.setInt(1, userId);
            
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellidoPaterno(rs.getString("apellidoPaterno"));
                usuario.setApellidoMaterno(rs.getString("apellidoMaterno"));
                usuario.setDomicilio(rs.getString("domicilio"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setSanciones(rs.getInt("sanciones"));
                usuario.setSanc_money(rs.getInt("sanc_money"));
            }
            rs.close();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return usuario;
    
    }
    
}
