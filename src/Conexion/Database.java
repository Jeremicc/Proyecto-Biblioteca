/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author iJeremicc
 */
public class Database {
    protected Connection conexion;
    // Usa el driver moderno de MySQL si es posible
    private final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    // Agrega parámetros adicionales si es necesario
    private final String DB_URL = "jdbc:mysql://localhost:3306/bibliotecaProj";
    
    private final String USER = "root";
    private final String PASS = "1234";
    
    public void Conectar() throws ClassNotFoundException {
        try {
            // Carga el controlador JDBC antes de la conexión
            Class.forName(JDBC_DRIVER);
            // Establece la conexión con la base de datos
            conexion = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Conexion exitosa a la base de datos.");
        } catch (SQLException ex) {
            Logger.getLogger(Database.class.getName()).log(Level.SEVERE, "Error al conectar a la base de datos", ex);
            // Aquí puedes lanzar una excepción o manejar el error según necesites
        }
    }
    
    public void Cerrar() throws SQLException {
        if (conexion != null) {
            if (!conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexion cerrada correctamente.");
            }
        }
    }
}
