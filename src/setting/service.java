/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package setting;

import javafx.scene.control.Alert;


public class service
{
    SettingscController control;

    service(SettingscController aThis) {
        this.control=aThis;
        
    }
    public void loadSettings() {
    dao dao = new dao();
    model m = dao.getSettings();

    if (m != null) {
        control.shopname.setText(m.getShop_name());
        control.shopphone.setText(m.getShop_number());
        control.shopadd.setText(m.getShop_address());
        control.shopgst.setText(m.getShop_gstno());
       
    }
    }
    public void updateShopInfoBtn() {
    String name = control.shopname.getText();
    String phone = control.shopphone.getText();
    String address = control.shopadd.getText();
    String gst = control.shopgst.getText();

    dao d = new dao();
    boolean updated = d.updateShopInfo(name, phone, address, gst);

    if (updated) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Shop Information Updated Successfully!");
        alert.showAndWait();
    } else {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Failed");
        alert.setHeaderText(null);
        alert.setContentText("Update Failed!");
        alert.showAndWait();
    }
}

     public void gstsetting() {
    dao dao = new dao();
    model m = dao.getanddiscount();

    if (m != null) {
        control.gst.setText(String.valueOf(m.getGst_rate()));
        control.discount1.setText(String.valueOf(m.getDiscount()));
        
       
    }
    
 
  
       
    }
    public void updateGstAndDiscount() {
    int gstValue = Integer.parseInt(control.gst.getText());
    int discountValue = Integer.parseInt(control.discount1.getText());

    dao dao = new dao();
    boolean success = dao.updateGstAndDiscount(gstValue, discountValue);

    if (success) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("GST & Discount Updated Successfully!");
        alert.showAndWait();
    } else {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Failed");
        alert.setHeaderText(null);
        alert.setContentText("Update Failed!");
        alert.showAndWait();
    }
}

    
}

