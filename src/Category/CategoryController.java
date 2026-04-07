/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Category;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class CategoryController implements Initializable {
    @FXML
    public AnchorPane catpane;
    @FXML
    public TextField txtcat;
    @FXML
    public Button add;
    @FXML
    public TableView<model> table;
    @FXML
    public TableColumn<model, Integer> cat_id;
    @FXML
    public TableColumn<model, String> cat_name;
    @FXML
    public Button back;
    
    service ser;
    @FXML
    public TextField txtid;

   
    @Override
    public void initialize(URL url, ResourceBundle rb)
    {
        ser = new service(this);
        ser.loadTable();
    }    

    @FXML
    private void addbtn(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
       ser.insertData();
    }

    @FXML
    private void backbtn(ActionEvent event) throws IOException 
    {
        ser.back();
    }
    
}
