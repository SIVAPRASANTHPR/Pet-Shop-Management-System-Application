/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package setting;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class SettingscController implements Initializable {
    @FXML
    public AnchorPane pane;
   
    @FXML
    public TextField shopname;
    @FXML
    public TextField shopphone;
    @FXML
    public TextField shopadd;
    @FXML
    public TextField shopgst;
    @FXML
    public TextField gst;
    @FXML
    public Button update;
    @FXML
    public Button gstupdate;

    service ser;
    @FXML
    public TextField discount1;
  
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ser = new service(this);
        ser.loadSettings();
        ser.gstsetting();
       
    }

    @FXML
    private void updatebtn(ActionEvent event)
    {
        ser.updateShopInfoBtn();
    }

    @FXML
    private void gstupdateclicked(ActionEvent event)
    {
        ser.updateGstAndDiscount();
    }
    
}
