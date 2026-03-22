/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Mavenproject3 {

    public static void main(String[] args) {
        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/usuarios2";
        Connection conexion;
        Statement statement;
        ResultSet rs;
       
        try {
            conexion = DriverManager.getConnection(url, usuario, password);
            statement =conexion.createStatement();
            rs = statement.executeQuery("SELECT * FROM `usuarios`");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));
            
            }
            // insercion datos
            statement.execute("INSERT INTO `usuarios` (`id`, `nombre`) VALUES (NULL, 'sseee');");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM `usuarios`");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));}
            
            //actualizacion 
             statement.execute("UPDATE `usuarios` SET `nombre` = 'luisa' WHERE `usuarios`.`id` = 1;");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM `usuarios`");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));}
            
             //borrador
             statement.execute("DELETE FROM `usuarios` WHERE `usuarios`.`id` = 3;");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM `usuarios`");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));}
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Mavenproject3.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
