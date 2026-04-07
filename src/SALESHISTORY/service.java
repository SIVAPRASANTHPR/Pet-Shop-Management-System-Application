/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SALESHISTORY;

import java.io.IOException;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service 
{   dao d=new dao();
    SaleshistoryscController control;

    service(SaleshistoryscController aThis)
    {
        this.control=aThis;
        
    }
     public ObservableList<model> getAllProducts() {
        return d.getsaleshistory();
    }
    public void loadTableData() {
        control.bill_no.setCellValueFactory(new PropertyValueFactory<>("id"));
        control.bill_date.setCellValueFactory(new PropertyValueFactory<>("date"));
        control.customer_name.setCellValueFactory(new PropertyValueFactory<>("cus_name"));
        control.item.setCellValueFactory(new PropertyValueFactory<>("items"));
        control.amount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        control.phone_no.setCellValueFactory(new PropertyValueFactory<>("phoneno"));
        control.pay_med.setCellValueFactory(new PropertyValueFactory<>("pay"));

        control.stable.setItems(d.getsaleshistory());
    }
 
}
