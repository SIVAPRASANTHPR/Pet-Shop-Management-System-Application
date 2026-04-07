/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SALESHISTORY;

import java.net.URL;
import java.sql.Date;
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
public class SaleshistoryscController implements Initializable {

    service ser;
    @FXML
    public AnchorPane pane;
    @FXML
    public TableView<model> stable;
    @FXML
    public TableColumn<model, Integer> bill_no;
    @FXML
    public TableColumn<model, Date> bill_date;
    @FXML
    public TableColumn<model, String> customer_name;
    @FXML
    public TableColumn<model, Integer> item;
    @FXML
    public TableColumn<model, Integer> amount;
    @FXML
    public TableColumn<model, String> phone_no;
    @FXML
    public TableColumn<model, String> pay_med;
    @FXML
    public Button back;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
      ser = new service(this);
      ser.loadTableData();
    }    

    @FXML
    private void backclick(ActionEvent event) {
    }
    
}
