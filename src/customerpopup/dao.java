/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package customerpopup;

import java.sql.Connection;
import java.sql.PreparedStatement;
import subcategory.jdconnect;

/**
 *
 * @author sivap
 */
public class dao {
     public boolean insert(model m) {

        String sql = "INSERT INTO customers "
                   + "(name, phone_no, email, address) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = jdconnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getPhone());
            ps.setString(3, m.getEmail());
            ps.setString(4, m.getAddress());
            

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

   
}
