/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package subcategory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sivap
 */
public class dao 
{
 


    public List<model> getAllCategories() {

        List<model> list = new ArrayList<>();

        String sql = "SELECT cat_name FROM category";

        try (Connection con = jdconnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(
                    new model(
                       
                        rs.getString("cat_name")
                    )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public boolean insert(model m) {

        String sql = "INSERT INTO sub_category "
                   + "(cat_name, scat_name, quantity, certificate, details, price,stock) "
                   + "VALUES (?, ?, ?, ?, ?, ?,?)";

        try (Connection con = jdconnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getScat_name());
            ps.setInt(3, m.getQuantity());
            ps.setString(4, m.getCerificate());
            ps.setString(5, m.getDetails());
            ps.setDouble(6, m.getPrice());
            ps.setString(7, m.getStock());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
   public boolean update(model m) {

    String sql = "UPDATE sub_category SET "
               + "cat_name=?, scat_name=?, quantity=?, "
               + "certificate=?, details=?, price=?, stock=? "
               + "WHERE id=?";

    try (Connection con = jdconnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, m.getName());
        ps.setString(2, m.getScat_name());
        ps.setInt(3, m.getQuantity());
        ps.setString(4, m.getCerificate());
        ps.setString(5, m.getDetails());
        ps.setDouble(6, m.getPrice());
        ps.setString(7, m.getStock());
        ps.setInt(8, m.getId());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}


}

    

