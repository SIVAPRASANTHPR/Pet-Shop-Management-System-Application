/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package signupscreen3;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class Sc3Controller implements Initializable {
    @FXML
    public Button create;
    @FXML
    public TextField txtuser;
    @FXML
    public TextField txtpws;
    
    service ser;
    @FXML
    public Pane panel3;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ser= new service(this);
    }    

    @FXML
    private void createclicked(ActionEvent event) throws ClassNotFoundException, SQLException, IOException
    {
        ser.add();
    }
    
}
