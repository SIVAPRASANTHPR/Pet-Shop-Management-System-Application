/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inventory;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class InventoryscController implements Initializable {
    @FXML
    public Pane opan;
    @FXML
    public TableView<model> table;
    @FXML
    public TableColumn<model, Integer> id;
    @FXML
    public TableColumn<model, String> cat_name;
    @FXML
    public TableColumn<model, String> subcat_name;
    @FXML
    public TableColumn<model, Integer> qty;
    @FXML
    public TableColumn<model, String> certificate;
    @FXML
    public TableColumn<model, String> del;
    @FXML
    public TableColumn<model, Double> price;
    @FXML
    public TableColumn<model, String> stock;
    @FXML
    public Button update;

    service ser;
    @FXML
    public Button backclick;
    @FXML
    public TextField stock2;
    @FXML
    public TextField qty2;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ser = new service(this);
        ser.loadTable();
    }    

    @FXML
    private void tableclick(MouseEvent event) 
    {
        ser.tableclick();
    }

    @FXML
    private void updatebtn(ActionEvent event) 
    {
        ser.update();
    }

    @FXML
    private void backbtn(ActionEvent event) throws IOException
    {
        ser.back();
    }
    
}
