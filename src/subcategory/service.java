/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package subcategory;

import static com.sun.deploy.config.JREInfo.clear;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import static java.util.Collections.list;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service {
    SubcategoryController control;
    service(SubcategoryController aThis) {
      this.control=aThis;
    }
    private final dao dao = new dao();

    public List<model> fetchCategories() {
        return dao.getAllCategories();
    }
    public void loadCategoryCombo() {
        control.combo.setItems(
            FXCollections.observableArrayList(
            fetchCategories()
            )
        );
    }
  

    public boolean save(model model) {
        return dao.insert(model);
    }


private void showAlert(AlertType type, String title, String msg) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(msg);
    alert.showAndWait();
}

  
public void add(){

    model selectedCat = control.combo.getValue();

if (selectedCat == null) {
    showAlert(AlertType.WARNING, "Warning", "Please select category");
    return;
}

    if (control.subc.getText().isEmpty() ||
        control.qty.getText().isEmpty() ||
        control.price.getText().isEmpty()) {

        showAlert(AlertType.WARNING, "Warning", "Fill all required fields");
        return;
    }

    try {
    model m = new model(
    selectedCat.getName(),
    control.subc.getText(),
    Integer.parseInt(control.qty.getText()),
    control.cer.getText(),
    control.del.getText(),
    Double.parseDouble(control.price.getText()),
    control.stock1.getText()
);


        boolean status = dao.insert(m);

        if (status) {
            showAlert(AlertType.INFORMATION, "Success", "Inserted Successfully");
            clearFields();
        } else {
            showAlert(AlertType.ERROR, "Error", "Insert Failed");
        }

    } catch (NumberFormatException e) {
        showAlert(AlertType.ERROR, "Error", "Quantity and Price must be numbers");
    }
}

public void clearFields() {
    control.subc.clear();
    control.qty.clear();
    control.cer.clear();
    control.del.clear();
    control.price.clear();
    control.combo.setValue(null);
    control.stock1.clear();
}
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

        control.sid.setCellValueFactory(new PropertyValueFactory<>("id"));
        control.cat.setCellValueFactory(new PropertyValueFactory<>("name"));
         control.scat.setCellValueFactory(new PropertyValueFactory<>("scat_name"));
          control.sqty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
           control.sdel.setCellValueFactory(new PropertyValueFactory<>("details"));
            control.scer.setCellValueFactory(new PropertyValueFactory<>("cerificate"));
             control.sprice.setCellValueFactory(new PropertyValueFactory<>("price"));
              control.stock.setCellValueFactory(new PropertyValueFactory<>("stock"));
             
        

        control.subtable.setItems(list);
    }
public void back() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/admin/adminscreen.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.opan.getScene().getWindow().hide();
    }
public void update() {

    model selected = control.subtable.getSelectionModel().getSelectedItem();

    if (selected == null) {
        showAlert(Alert.AlertType.WARNING, "Warning", "Select row to update");
        return;
    }

    model m = new model(
        selected.getId(),                       // 🔥 ID important
        control.combo.getValue().getName(),
        control.subc.getText(),
        Integer.parseInt(control.qty.getText()),
        control.cer.getText(),
        control.del.getText(),
        Double.parseDouble(control.price.getText()),
            control.stock1.getText()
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
     model m = control.subtable.getSelectionModel().getSelectedItem();
    if (m == null) return;

    control.subc.setText(m.getScat_name());
    control.qty.setText(String.valueOf(m.getQuantity()));
    control.cer.setText(m.getCerificate());
    control.del.setText(m.getDetails());
    control.price.setText(String.valueOf(m.getPrice()));
    control.stock1.setText(m.getStock());

  
    for (model c : control.combo.getItems()) {
        if (c.getName().equals(m.getName())) {
            control.combo.setValue(c);
            break;
        }
    }
}

}
