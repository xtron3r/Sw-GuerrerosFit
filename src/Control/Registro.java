/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

/**
 *
 * @author PC-EXEQ
 */

import BASEDATOS.Conexion;
import Modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Registro {
    // Metodos Agregar Usuarios
    
    public boolean agregarcli(Usuario usuario) {
        
        try {
            Conexion conexion1 = new Conexion();
            Connection cnx = conexion1.obtenerConexion();
            
            String query = "";
            PreparedStatement stmt = cnx.prepareStatement(query);

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error SQL al agregar usuario" + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Error al agregar usuario" + e.getMessage());
            return false;
        }
    }
}
