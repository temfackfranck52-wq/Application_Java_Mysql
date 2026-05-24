
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author tresor
 */
public class Connecter {
     static Connection connection;
 public static Connection getConnection() {
 try {
 if(connection == null){
 Class.forName("com.mysql.cj.jdbc.Driver");


 connection = DriverManager.getConnection(
 "jdbc:mysql://localhost:3306/etude",
 "root",
 "2001"
 );
 System.out.println("Connexion réussie");
 }
 } catch (ClassNotFoundException | SQLException e) {
 System.out.println("Erreur connexion : " + e.getMessage());
 }
 return connection;
 }

    
}
