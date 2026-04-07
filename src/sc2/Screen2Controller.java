/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sc2;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class Screen2Controller implements Initializable {
    @FXML
    public VBox panel2;
    @FXML
    public TextField usernametxt;
    @FXML
    public TextField userpasstxt;
    @FXML
    public Button userloginbtn;
    
    service ser;

   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         ser = new service(this);
    }     

    @FXML
    private void loginclicked(ActionEvent event) throws ClassNotFoundException, SQLException, IOException
    {
        ser.checkuser();
    }

    
}
