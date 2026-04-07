/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package billingscreen;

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
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author sivap
 */
public class BillingscController implements Initializable {
    
    @FXML
    public TextField search;
    @FXML
    public TableView<model> table;
    @FXML
    public TableColumn<model, Integer> id;
    @FXML
    public TableColumn<model, String> cat_name;
    @FXML
    public TableColumn<model, String> sub_cat_name;
    @FXML
    public TableColumn<model, Integer> quantity;
    @FXML
    public TableColumn<model, String> certificate;
    @FXML
    public TableColumn<model, String> details;
    @FXML
    public TableColumn<model, Double> price;
    @FXML
    public TableColumn<model, String> stock;
    @FXML
    public Button add;
    @FXML
    public Button billing;
    @FXML
    public TextField date;
    @FXML
    public TextField time;
    @FXML
    public TableView<model> billtable;
    @FXML
    public TableColumn<model, String> cn;
    @FXML
    public TableColumn<model, String> scn;
    @FXML
    public TableColumn<model, String> c;
    @FXML
    public TableColumn<model, String> d;
    @FXML
    public TableColumn<model, Double> p;
    @FXML
    public TextField cusname;
    @FXML
    public TextField cus_no;
    @FXML
    public Button addside;
    @FXML
     public Button clearbill;
    @FXML
    public TextField subtotal;
    @FXML
    public TextField discount;
    @FXML
    public TextField gst;
    @FXML
    public TextField grand_total;
    @FXML
    public Button back;

    service ser;
    @FXML
    public Pane pan;
    @FXML
    private Pane combo;
    @FXML
    public ComboBox<String> combo1;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       ser = new service(this);
       ser.datetime();
       ser.loadTable();
       ser.settable();
       ser.Search();
       ser.gstanddiscountload();
       
       
      combo1.setItems(FXCollections.observableArrayList("CASH","UPI","CARD"));
        combo1.setOnAction (event->{
        String selectedpayment=combo1.getValue();
            System.out.println("payment selected:"+selectedpayment);
            
            
    }

    );
        
        subtotal.textProperty().addListener((obs,oldVal,newVal)-> ser.calculate());
                discount.textProperty().addListener((obs,oldVal,newVal)-> ser.calculate());
                        gst.textProperty().addListener((obs,oldVal,newVal)-> ser.calculate());
                        
                        
                           billtable.getItems().addListener((javafx.collections.ListChangeListener.Change<? extends model> change) -> {
                               ser.subtotalcalculate();
        
        
    });
                        


    }    
    
 
   

   

    @FXML
    private void addbtn(ActionEvent event)
    {
       ser.addToBill();
    }

    @FXML
    private void billclicked(ActionEvent event) 
    {
        ser.popupbill();
        ser.insert();
    }

    @FXML
    private void clearbillclicked(ActionEvent event) {
    }

    @FXML
    private void backclicked(ActionEvent event) throws IOException 
    {
        ser.back();
    }

    @FXML
    private void tableclicked(MouseEvent event) {
    }

    @FXML
    private void addcus(ActionEvent event) throws IOException 
    {
        ser.addside();
    }
    
   
    }
    

