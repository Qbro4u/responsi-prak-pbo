/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.*;
import javax.swing.JOptionPane;

public class KoneksiDB {
    static final String url = "jdbc:mysql://localhost/data";
    static final String user = "root";
    static final String pass = "";
    
    Connection conn;
    
    Statement stmt;
    
    public  KoneksiDB(){
        try{
//            class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pass);
            stmt = conn.createStatement();
        } catch(Exception e){
            JOptionPane.showMessageDialog(null,"Koneksi Gagal: " + e.getMessage());
        }
    }
    public Connection getConnection(){
        return conn;
    }
}
