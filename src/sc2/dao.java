/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sc2;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class dao
{
  
  
  public model jdbcconnect(model data) throws ClassNotFoundException, SQLException
  {
      model udata = new model();
      Connection con = jdbcconnection.connect();
      PreparedStatement psm = con.prepareStatement("select name, password from securitypage where name = ?");

      psm.setString(1, data.getName());
      
      
      ResultSet rs = psm.executeQuery();
      if(rs.next())
      {
          udata.setName(rs.getString("name"));
           udata.setPassword(rs.getString("password"));
      }
      return udata;
  }
}
