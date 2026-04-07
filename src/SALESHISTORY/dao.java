/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SALESHISTORY;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author sivap
 */
public class dao 
{
    

    public ObservableList<model> getsaleshistory() {
        ObservableList<model> list = FXCollections.observableArrayList();

        String sql = "SELECT * FROM bills"; // Your table name

        try (Connection con = jdconnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new model(
                        rs.getInt("bill_no"),
                        rs.getDate("bill_date"),
                        rs.getString("customer_name"),
                        rs.getInt("items"),
                        rs.getInt("amount"),
                rs.getString("phone_no"),
                rs.getString("paymethod")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}


