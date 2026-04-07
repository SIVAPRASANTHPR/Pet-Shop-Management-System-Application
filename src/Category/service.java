/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Category;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service 
{
    dao d=new dao();
    CategoryController control;
  ObservableList<model> list = FXCollections.observableArrayList();
    service(CategoryController aThis) {
        this.control =aThis;
    }
   public void insertData() {
        String sql = "INSERT INTO category(cat_id, cat_name) VALUES (?, ?)";

    try (Connection con = dao.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, Integer.parseInt(control.txtid.getText()));
        ps.setString(2, control.txtcat.getText());

        int rows = ps.executeUpdate(); // important

        if (rows > 0) {

            // ✅ SUCCESS ALERT
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Category inserted successfully!");
            alert.showAndWait();

            loadTable(); // refresh table
            control.txtid.clear();
            control.txtcat.clear();
        }

    } catch (Exception e) {

        // ❌ ERROR ALERT
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Insert Failed");
        alert.setContentText(e.getMessage());
        alert.showAndWait();

        e.printStackTrace();
    }
}

  
    public void loadTable() {

        list.clear();

        String sql = "SELECT * FROM category";

        try (Connection con = dao.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new model(
                    rs.getInt("cat_id"),
                    rs.getString("cat_name")
                   
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        control.cat_id.setCellValueFactory(new PropertyValueFactory<>("cat_id"));
        control.cat_name.setCellValueFactory(new PropertyValueFactory<>("cat_name"));
        

        control.table.setItems(list);
    }
    public void back() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/admin/adminscreen.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.catpane.getScene().getWindow().hide();
    }
}












