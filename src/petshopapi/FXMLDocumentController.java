/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petshopapi;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import javafx.scene.layout.VBox;

/**
 *
 * @author sivap
 */
public class FXMLDocumentController implements Initializable {
    
    
    @FXML
    public VBox panel1;
    @FXML
    public Button login;
    @FXML
    public Button signup;
    
   service ser;
    @FXML
    public Button admin;
   
    
    @Override
    public void initialize(URL url, ResourceBundle rb)
    {
       ser = new service(this);
    }    

    @FXML
    private void loginclicked(ActionEvent event) throws IOException
    {
        ser.login();
    }

    @FXML
    private void signupclicked(ActionEvent event) throws IOException
    {
        ser.signup();
    }

    @FXML
    private void adminclick(ActionEvent event) throws IOException 
    {
        ser.admin();
    }
    
}
