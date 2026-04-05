/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal_ilib;

import Conexion.Database;
import Entidad.Libros;

import interfacesDa.DAOBooks;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author iJeremicc
 */
public class DAOLibros extends Database implements DAOBooks{

    @Override
    public void registrar(Libros libros) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO libros(titulo, fecha, author, category, edicion, idioma, paginas, description, ejemplares, stock, disponible) VALUES(?,?,?,?,?,?,?,?,?,?,?);");
            st.setString(1, libros.getTitulo());
            st.setString(2, libros.getFecha());
            st.setString(3, libros.getAuthor());
            st.setString(4, libros.getCategory());
            st.setString(5, libros.getEdicion());
            st.setString(6, libros.getIdioma());
            st.setString(7, libros.getPaginas());
            st.setString(8, libros.getDescription());
            st.setString(9, libros.getEjemplares());
            st.setInt(10, libros.getStock());
            st.setInt(11, libros.getDisponibles());
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(Libros libros) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("UPDATE libros SET titulo = ?, fecha = ?, author = ?, category = ?, edicion = ?, idioma = ?, paginas = ?, description = ?, ejemplares = ?, stock = ?, disponible = ? WHERE id = ?");
            st.setString(1, libros.getTitulo());
            st.setString(2, libros.getFecha());
            st.setString(3, libros.getAuthor());
            st.setString(4, libros.getCategory());
            st.setString(5, libros.getEdicion());
            st.setString(6, libros.getIdioma());
            st.setString(7, libros.getPaginas());
            st.setString(8, libros.getDescription());
            st.setString(9, libros.getEjemplares());
            st.setInt(10, libros.getStock());
            st.setInt(11, libros.getDisponibles());
            st.setInt(12, libros.getIdLibro());
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void eliminar(int bookId) throws Exception {
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM libros WHERE id = ?;");
            st.setInt(1, bookId);
            st.executeUpdate();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public List<Libros> listar(String title) throws Exception {
        List<Libros> lista = null;
        try {
            this.Conectar();
            String Query = title.isEmpty() ? "SELECT * FROM libros;" : "SELECT * FROM libros WHERE title LIKE '%" + title + "%';";
            PreparedStatement st = this.conexion.prepareStatement(Query);
            
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Libros libros = new Libros();
                libros.setIdLibro(rs.getInt("id"));
                libros.setTitulo(rs.getString("titulo"));
                libros.setFecha(rs.getString("fecha"));
                libros.setAuthor(rs.getString("author"));
                libros.setCategory(rs.getString("category"));
                libros.setEdicion(rs.getString("edicion"));
                libros.setIdioma(rs.getString("idioma"));
                libros.setPaginas(rs.getString("paginas"));
                libros.setDescription(rs.getString("description"));
                libros.setEjemplares(rs.getString("ejemplares"));
                libros.setStock(rs.getInt("stock"));
                libros.setDisponibles(rs.getInt("disponible"));
                lista.add(libros);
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
    public Libros getBookById(int bookId) throws Exception {
        Libros libros = null;
        
        try {
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM libros WHERE id = ? LIMIT 1;");
            st.setInt(1, bookId);
            
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
                libros = new Libros();
                libros.setIdLibro(rs.getInt("id"));
                libros.setTitulo(rs.getString("titulo"));
                libros.setFecha(rs.getString("fecha"));
                libros.setAuthor(rs.getString("author"));
                libros.setCategory(rs.getString("category"));
                libros.setEdicion(rs.getString("edicion"));
                libros.setIdioma(rs.getString("idioma"));
                libros.setPaginas(rs.getString("paginas"));
                libros.setDescription(rs.getString("description"));
                libros.setEjemplares(rs.getString("ejemplares"));
                libros.setStock(rs.getInt("stock"));
                libros.setDisponibles(rs.getInt("disponible"));
            }
            rs.close();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.Cerrar();
        }
        return libros;
    
    }
    
}
