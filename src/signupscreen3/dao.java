/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package signupscreen3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author sivap
 */
public class dao
{
   public int conntectjdbc(model data) throws ClassNotFoundException, SQLException
   {
       Class.forName("org.postgresql.Driver");
       Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/petshopapi", "postgres", "1511");
       PreparedStatement psm = con.prepareStatement("insert into securitypage(name,password)values(?,?)");
       psm.setString(1,data.getName());
       psm.setString(2,data.getPassword());
       
       return psm.executeUpdate();
      
       
   }
}
