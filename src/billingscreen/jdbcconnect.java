/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package billingscreen;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author sivap
 */
public class jdbcconnect 
{
     public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/petshopapi","postgres","1511");
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
     }
    
}
