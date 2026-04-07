/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package subcategory;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author sivap
 */
public class jdconnect 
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
