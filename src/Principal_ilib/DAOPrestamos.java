/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal_ilib;

import Conexion.Database;
import Entidad.Libros;
import Entidad.Prestamos;
import Entidad.Usuario;
import interfacesDa.DAOLendings;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author iJeremicc
 */
public class DAOPrestamos extends Database implements DAOLendings{

    @Override
    public void registrar(Prestamos prestamos) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO prestamos(user_id, book_id, date_out) VALUES(?,?,?);");
            st.setInt(1, prestamos.getUsuarioId());
            st.setInt(2, prestamos.getLibroId());
            st.setString(3, prestamos.getFechaSalida());
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(Prestamos prestamos) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("UPDATE prestamos SET user_id = ?, book_id = ?, date_out = ?, date_return = ? WHERE id = ?");
            st.setInt(1, prestamos.getUsuarioId());
            st.setInt(2, prestamos.getLibroId());
            st.setString(3, prestamos.getFechaSalida());
            st.setString(4, prestamos.getFechaRetorno());
            st.setInt(5, prestamos.getIdPrestamos());
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public Prestamos getLending(Usuario usuario, Libros libros) throws Exception {
        Prestamos prestamos = null;
        
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM prestamos WHERE user_id = ? AND book_id = ? AND date_return IS NULL ORDER BY id DESC LIMIT 1");
            st.setInt(1, usuario.getIdUsuario());
            st.setInt(2, libros.getIdLibro());
            
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                prestamos = new Prestamos();
                prestamos.setIdPrestamos(rs.getInt("id"));
                prestamos.setUsuarioId(rs.getInt("user_id"));
                prestamos.setLibroId(rs.getInt("book_id"));
                prestamos.setFechaSalida(rs.getString("date_out"));
                prestamos.setFechaRetorno(rs.getString("date_return"));
            }
            
            st.close();
            rs.close();
        } catch (Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        
        return prestamos;
    }

    @Override
    public List<Prestamos> listar() throws Exception {
        List<Prestamos> lista = null;
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM prestamos ORDER BY id DESC");
            
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Prestamos prestamos = new Prestamos();
                prestamos.setIdPrestamos(rs.getInt("id"));
                prestamos.setUsuarioId(rs.getInt("user_id"));
                prestamos.setLibroId(rs.getInt("book_id"));
                prestamos.setFechaSalida(rs.getString("date_out"));
                prestamos.setFechaRetorno(rs.getString("date_return"));
                lista.add(prestamos);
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
    
}
