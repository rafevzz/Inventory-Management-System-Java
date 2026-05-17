/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;

 
public class ConnectionProvider {
    public static Connection getcon() throws SQLException{
      
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/inventory","root","rehan#1908");
        //System.out.print("hello");
        return con;
        
        } catch (ClassNotFoundException ex) {
            System.getLogger(ConnectionProvider.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
        
    }           
    
}
