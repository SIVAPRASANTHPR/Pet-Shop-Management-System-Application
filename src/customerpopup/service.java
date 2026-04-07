/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package customerpopup;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javafx.scene.control.Alert;


public class service {
    PopupscController control;
    service(PopupscController aThis) {
       this.control=aThis;
    }
     dao dao=new dao();

public void saveCustomer() {

    
    String name = control.nametxt.getText();
    String phone = control.phonetxt.getText();
    String email = control.email.getText();
    String address = control.address.getText();

    
    model m = new model( name, phone, email, address);

    
   
    boolean status = dao.insert(m);

    if (status) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Customer Inserted Successfully!");
        alert.showAndWait();

        // Clear fields
        control.nametxt.clear();
        control.phonetxt.clear();
        control.email.clear();
        control.address.clear();
    } 
    else {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Insert Error");
        alert.setHeaderText(null);
        alert.setContentText("Failed to Insert Customer!");
        alert.showAndWait();
    }
}


}