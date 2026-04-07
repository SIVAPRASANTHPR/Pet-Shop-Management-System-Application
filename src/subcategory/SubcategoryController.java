/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package subcategory;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class SubcategoryController implements Initializable {
    @FXML
    public AnchorPane opan;
    @FXML
    public TextField subc;
    @FXML
    public Button add;
    @FXML
    public ComboBox<model> combo;
    @FXML
     public Button update;
    @FXML
    public Button back;
    @FXML
    public TextField qty;
    
    @FXML
    public TextField cer;
    @FXML
    public TextArea del;
    @FXML
    public TextField price;

    service ser;
    @FXML
    public TableView<model> subtable;
    @FXML
    public TableColumn<model, Integer> sid;
    @FXML
    public TableColumn<model, String> cat;
    @FXML
   public TableColumn<model, String> scat;
    @FXML
    public TableColumn<model, Integer> sqty;
    @FXML
    public TableColumn<model, String> scer;
    @FXML
    public TableColumn<model, String> sdel;
    @FXML
    public TableColumn<model,Double> sprice;
    @FXML
    public TableColumn<model, String> stock;
    @FXML
    public TextField stock1;
    
    

   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ser=new service(this);
        ser.fetchCategories();
        ser.loadCategoryCombo();
        ser.loadTable();
    }    

    @FXML
    private void addbtn(ActionEvent event)
    {
        ser.add();
        ser.clearFields();
       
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

    @FXML
    private void tableclick(MouseEvent event)
    {
        ser.tableclick();
    }
    
    
}
