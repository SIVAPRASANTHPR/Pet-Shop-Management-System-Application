/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package homepage4;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class Homesc4Controller implements Initializable
{

    
    service ser;
    
    @FXML
    public Button inventory;
    @FXML
    public AnchorPane homepane;
    @FXML
    public Button bill;
    @FXML
    public Button setting;
    @FXML
    private Button customerdetails;
    @FXML
    private Button saleshistory;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ser = new service(this);
    }    

    @FXML
    private void inventoryclick(ActionEvent event) throws IOException
    {
        ser.inventory();
    }

    @FXML
    private void billclick(ActionEvent event) throws IOException
    {
        ser.bill();
    }

    @FXML
    private void settingbtn(ActionEvent event) throws IOException
    {
        ser.settings();
    }

    @FXML
    private void customerdetailsclcik(ActionEvent event) throws IOException
    {
        ser.customers();
    }

    @FXML
    private void saleshistoryclicked(ActionEvent event) throws IOException 
    {
        ser.saleshistory();
    }

   
}
