/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package customerhistory;

import java.io.IOException;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service {
    dao d=new dao();
    ChscController control;
    service(ChscController aThis) {
       this.control=aThis;
    }
     public ObservableList<model> getAllcustomer() {
        return d.getsaleshistory();
    }
    public void loadTableData() {
        control.cname.setCellValueFactory(new PropertyValueFactory<>("name"));
        control.cphno.setCellValueFactory(new PropertyValueFactory<>("phone_no"));
        control.cadd.setCellValueFactory(new PropertyValueFactory<>("address"));
        control.cemail.setCellValueFactory(new PropertyValueFactory<>("email"));
        

        control.ctable.setItems(d.getsaleshistory());
    }
    public void back() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/homepage4/homesc4.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.pane.getScene().getWindow().hide();
}
}
