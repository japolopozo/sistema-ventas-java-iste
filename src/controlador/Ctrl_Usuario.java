/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import conexion.Conexion;
import java.beans.Statement;
import modelo.Usuario;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.*;
import modelo.Cliente;

/**
 *
 * @author Jonathan Apolo Dj
 */
public class Ctrl_Usuario {

    //metodo iniciar sesion
    public boolean loginUser(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        String sql = "select usuario, password from tb_usuario where usuario='" + objeto.getUsuario() + "' and password = '" + objeto.getPassword() + "'";
        Statement st = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = cn.prepareStatement(sql);
            rs = pst.executeQuery(sql);
            if (rs.next()) {
                respuesta = true;
            }
            rs.close();

        } catch (SQLException e) {
            System.out.println("Error al iniciar sesión");
            JOptionPane.showMessageDialog(null, "Error al iniciar sesión");
        }
        return respuesta;

    }
    
    
    //metodo guardar usuario
    public boolean guardar(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("insert into tb_usuario values(?,?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);//id
            consulta.setString(2, objeto.getNombre());
            consulta.setString(3, objeto.getApellido());
            consulta.setString(4, objeto.getUsuario());
            consulta.setString(5, objeto.getPassword());
            consulta.setString(6, objeto.getTelefono());
            consulta.setString(7, objeto.getCorreo());
            consulta.setInt(8, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            //cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar usuario: " + e);

        }

        return respuesta;

    }

    //metodo para verificar si el cliente ya existe en la ddbb
    public boolean existeUsuario(String usuario) {
        boolean respuesta = false;
        String sql = "select usuario from tb_usuario where usuario ='" + usuario + "';";
        java.sql.Statement st;

        try {
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                respuesta = true;

            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuario: " + e);

        }

        return respuesta;

    }
    
    //metodo para actualizar un usuario
    
    public boolean actualizar(Usuario objeto, int idUsuario) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("update tb_usuario set nombre=?, apellido=?, usuario=?, password=?, telefono=?, correo=?, estado=? where idUsuario='" + idUsuario + "'");
            consulta.setString(1, objeto.getNombre());
            consulta.setString(2, objeto.getApellido());
            consulta.setString(3, objeto.getUsuario());
            consulta.setString(4, objeto.getPassword());
            consulta.setString(5, objeto.getTelefono());
            consulta.setString(6, objeto.getCorreo());           
            consulta.setInt(7, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            //cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e);

        }

        return respuesta;

    }

    //metodo eliminar usuario
    public boolean eliminar(int idUsuario) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("delete from tb_usuario where idUsuario='" + idUsuario + "'");
            consulta.executeUpdate();

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            //cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e);

        }

        return respuesta;

    }

}
