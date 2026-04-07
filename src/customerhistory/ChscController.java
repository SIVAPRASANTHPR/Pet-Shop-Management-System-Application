/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package customerhistory;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class ChscController implements Initializable {
    @FXML
    public AnchorPane pane;
    @FXML
    public TableView<model> ctable;
    @FXML
    public TableColumn<model, String> cname;
    @FXML
    public TableColumn<model, String> cphno;
    @FXML
    public TableColumn<model, String> cadd;
    @FXML
    public TableColumn<model, String> cemail;
    @FXML
    public Button back;

    service ser;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       ser=new service(this);
       ser.loadTableData();
    }    

    @FXML
    private void backbtn(ActionEvent event) throws IOException 
    {
        ser.back();
    }
    
}
