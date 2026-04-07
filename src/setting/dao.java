/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package setting;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author sivap
 */
public class dao 
{
  
    public model getSettings() {
    model m = null;
    String sql = "SELECT name, phone, address, shop_gst FROM shop_infromation LIMIT 1";

    try (Connection con = jdconnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            m = new model(
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("shop_gst")
               
            );
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return m;
}
 public model getanddiscount() {
    model m = null;
    String sql = "SELECT gst, discount FROM gst_setting LIMIT 1";

    try (Connection con = jdconnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            m = new model(
                rs.getInt("gst"),
                rs.getInt("discount")
                
               
            );
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return m;
}
public boolean updateGstAndDiscount(int gst, int discount) {
    String sql = "UPDATE gst_setting SET gst = ?, discount = ?";

    try (Connection con = jdconnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, gst);
        ps.setInt(2, discount);

        int row = ps.executeUpdate();
        return row > 0;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
public boolean updateShopInfo(String name, String phone, String address, String gst) {
    String sql = "UPDATE shop_infromation SET name = ?, phone = ?, address = ?, shop_gst = ?";

    try (Connection con = jdconnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setString(3, address);
        ps.setString(4, gst);

        int row = ps.executeUpdate();
        return row > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

    
}
