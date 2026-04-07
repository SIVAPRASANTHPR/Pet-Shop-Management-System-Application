/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package customerpopup;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class PopupscController implements Initializable {
    @FXML
    public AnchorPane pane;
    @FXML
    public TextField nametxt;
    @FXML
    public TextField phonetxt;
    @FXML
    public TextArea address;
    @FXML
    public TextField email;
    @FXML
    public Button update;

  service ser;
  
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ser=new service(this);
    }    

    @FXML
    private void updateclcik(ActionEvent event)
    {
        ser.saveCustomer();
    }
    
}
