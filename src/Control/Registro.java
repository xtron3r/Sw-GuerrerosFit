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
import java.sql.ResultSet;
import java.sql.SQLException;

public class Registro {
    
    //metodo inicio sesion buscar admin por usus //LISTO
    public Usuario InicioSesion(String usuarioInput, String contraseniaInput) {
        Usuario usuario = new Usuario();

        try {
            Conexion conexion1 = new Conexion();
            Connection cnx = conexion1.obtenerConexion();

            String query = "SELECT  usuario, contrasenia FROM usuario WHERE usuario = ? AND contrasenia = ? ";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, usuarioInput);
            stmt.setString(2, contraseniaInput);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setUsuario(rs.getString("usuario"));
                usuario.setContrasenia(rs.getString("contrasenia"));
            }
            rs.close();
            stmt.close();
            cnx.close();

        } catch (SQLException e) {
            System.out.println("Error SQL al encontrar  administrador" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error nombre administrador" + e.getMessage());
        }
        return usuario;
    }
    
    // Metodo Contar Usuarios
    
    public int ContarUsuarios() {
        
        int cantidadUsuarios = 0;

        try {
            Conexion conexion1 = new Conexion();
            Connection cnx = conexion1.obtenerConexion();

            String query = "SELECT  COUNT(*) AS total FROM usuario ";
            PreparedStatement stmt = cnx.prepareStatement(query);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                cantidadUsuarios = rs.getInt("total");
            }
            rs.close();
            stmt.close();
            cnx.close();

        } catch (SQLException e) {
            System.out.println("Error SQL al contar usuarios" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error al contar usuarios" + e.getMessage());
        }
        return cantidadUsuarios;
    }
}
