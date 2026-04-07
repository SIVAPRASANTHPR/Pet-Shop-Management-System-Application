/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package billingscreen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import subcategory.jdconnect;

/**
 *
 * @author sivap
 */
public class dao 
{
     public List<subcategory.model> getAllCategories() {

        List<subcategory.model> list = new ArrayList<>();

        String sql = "SELECT cat_name FROM category";

        try (Connection con = jdconnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(
                    new subcategory.model(
                       
                        rs.getString("cat_name")
                    )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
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
     public boolean insertSale( String dateText,String customer_name,int items,int amount, String phone_no,String paymethod) {
   
        String sql = "INSERT INTO bills (bill_date,customer_name,items,amount,  phone_no,paymethod) VALUES ( ?::timestamp, ?,?, ?,?,?)";
        try (Connection conn = jdconnect.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
           
SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
java.util.Date parsedDate = sdf.parse(dateText);


java.sql.Date sqlDate = new java.sql.Date(parsedDate.getTime());

            pst.setDate(1, sqlDate);
            pst.setString(2, customer_name);
            pst.setInt(3,items ); 

            pst.setInt(4, amount);
            pst.setString(5, phone_no);
            pst.setString(6, paymethod);

            int result = pst.executeUpdate();
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
}
}