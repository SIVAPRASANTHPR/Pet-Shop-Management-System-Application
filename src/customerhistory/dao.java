/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package customerhistory;

import SALESHISTORY.jdconnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author sivap
 */
public class dao {
    public ObservableList<model> getsaleshistory() {
        ObservableList<model> list = FXCollections.observableArrayList();

        String sql = "SELECT * FROM customers"; // Your table name

        try (Connection con = jdconnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new model(
                        rs.getString("name"),
                       
                rs.getString("phone_no"),
                        rs.getString("email"),
                rs.getString("address")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
