package Interfaces;

import java.util.logging.Level;
import java.util.logging.Logger;

import java.sql.*;
import javax.swing.JOptionPane;

public class conexion {
    Connection conectar = null;
    
    public Connection conectar(){
        try {
            //servidor, usuario.contrasena
            Class.forName("com.mysql.jdbc.Driver");
            conectar= DriverManager.getConnection("jdbc:mysql://localhost:3307/cuartouta", "root", "");
          //  JOptionPane.showMessageDialog(null, "Conectado");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
        return conectar;
    }
}