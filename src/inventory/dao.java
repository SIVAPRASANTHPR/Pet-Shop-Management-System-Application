/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import subcategory.jdconnect;

/**
 *
 * @author sivap
 */
public class dao {
    
     public boolean update(model m) {

    String sql = "UPDATE sub_category SET "
               + " quantity=?, "
               + "stock=? "
               + "WHERE id=?";

    try (Connection con = jdconnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

       
        ps.setInt(1, m.getQuantity());
        ps.setString(2,m.getStock());
        ps.setInt(3,m.getId());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
     
}
