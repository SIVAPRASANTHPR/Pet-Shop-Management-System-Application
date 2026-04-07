/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inventory;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service {
   InventoryscController control;
    service(InventoryscController aThis)
    {
        this.control=aThis;
      
    }
    dao dao=new dao();
    ObservableList<model> list = FXCollections.observableArrayList();
public void loadTable() {

        list.clear();

        String sql = "SELECT * FROM sub_category";

        try (Connection con = Category.dao.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new model(
                    rs.getInt("id"),
                    rs.getString("cat_name"),
                    rs.getString("scat_name"),
                    rs.getInt("quantity"),
                        rs.getString("certificate"),
                        rs.getString("details"),
                        rs.getDouble("price"),
                        rs.getString("stock")
                   
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        control.id.setCellValueFactory(new PropertyValueFactory<>("id"));
        control.cat_name.setCellValueFactory(new PropertyValueFactory<>("name"));
         control.subcat_name.setCellValueFactory(new PropertyValueFactory<>("scat_name"));
          control.qty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
           control.del.setCellValueFactory(new PropertyValueFactory<>("details"));
            control.certificate.setCellValueFactory(new PropertyValueFactory<>("cerificate"));
             control.price.setCellValueFactory(new PropertyValueFactory<>("price"));
             control.stock.setCellValueFactory(new PropertyValueFactory<>("Stock"));
        

        control.table.setItems(list);
    }
public void back() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/homepage4/homesc4.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.opan.getScene().getWindow().hide();
    }
public void update() {

    model selected = control.table.getSelectionModel().getSelectedItem();

    if (selected == null) {
        showAlert(Alert.AlertType.WARNING, "Warning", "Select row to update");
        return;
    }

    model m = new model(
             selected.getId(),          
            Integer.parseInt(control.qty2.getText()),
            control.stock2.getText()
    );

    if (dao.update(m)) {
        showAlert(Alert.AlertType.INFORMATION, "Success", "Updated Successfully");
        loadTable();
        clearFields();
    } else {
        showAlert(Alert.AlertType.ERROR, "Error", "Update Failed");
    }
}
public void tableclick(){
     model m = control.table.getSelectionModel().getSelectedItem();
    if (m == null) return;

   
    control.qty2.setText(String.valueOf(m.getQuantity()));
    control.stock2.setText(m.getStock());

  
    
    
}
private void showAlert(Alert.AlertType type, String title, String msg) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(msg);
    alert.showAndWait();
}
public void clearFields() {
    
    control.qty2.clear();
    control.stock2.clear();
}

}
