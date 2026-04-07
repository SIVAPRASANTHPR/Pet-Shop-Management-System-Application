/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package billingscreen;

import java.io.IOException;
import static java.lang.Double.parseDouble;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.print.PrinterJob;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service 
{
    BillingscController control;
    

    service(BillingscController aThis) 
    {
        this.control =aThis;
         
    }
    dao d=new dao();
    public void datetime(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        control.date.setText(now.format(dateFormatter));
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
        control.time.setText(now.format(timeFormatter));
        
    }
    ObservableList<model> list = FXCollections.observableArrayList();
public void loadTable() {

        list.clear();

        String sql = "SELECT * FROM sub_category";

        try (Connection con = Category.dao.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new model(
                    rs.getInt("id"),
                    rs.getString("cat_name"),
                    rs.getString("scat_name"),
                    rs.getInt("quantity"),
                        rs.getString("certificate"),
                        rs.getString("details"),
                        rs.getDouble("price"),
                        rs.getString("stock")
                   
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        control.id.setCellValueFactory(new PropertyValueFactory<>("id"));
        control.cat_name.setCellValueFactory(new PropertyValueFactory<>("name"));
         control.sub_cat_name.setCellValueFactory(new PropertyValueFactory<>("scat_name"));
          control.quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
           control.details.setCellValueFactory(new PropertyValueFactory<>("details"));
            control.certificate.setCellValueFactory(new PropertyValueFactory<>("cerificate"));
             control.price.setCellValueFactory(new PropertyValueFactory<>("price"));
              control.stock.setCellValueFactory(new PropertyValueFactory<>("stock"));
             
        

        control.table.setItems(list);
    }
public void back() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/homepage4/homesc4.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.pan.getScene().getWindow().hide();
    }
 private final ObservableList<model> billItems = FXCollections.observableArrayList();
 public void addToBill() {
        model selected = control.table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select an item first!");
            alert.showAndWait();
            return;
        }

        billItems.add(selected);
        control.billtable.setItems(billItems);
        
        subtotalcalculate();
    }
 
 
 public void settable(){
  
        control.cn.setCellValueFactory(new PropertyValueFactory<>("name"));
         control.scn.setCellValueFactory(new PropertyValueFactory<>("scat_name"));
         
           control.d.setCellValueFactory(new PropertyValueFactory<>("details"));
            control.c.setCellValueFactory(new PropertyValueFactory<>("cerificate"));
             control.p.setCellValueFactory(new PropertyValueFactory<>("price"));
              
 }
 
FilteredList<model> filteredData;


public void Search() {
    // Wrap list in FilteredList
    FilteredList<model> filteredData = new FilteredList<>(list, b -> true);

    control.search.textProperty().addListener((observable, oldValue, newValue) -> {
        filteredData.setPredicate(item -> {

            if (newValue == null || newValue.isEmpty()) {
                return true;
            }

            String lowerCaseFilter = newValue.toLowerCase();

            return item.getName().toLowerCase().contains(lowerCaseFilter) ||
                   item.getScat_name().toLowerCase().contains(lowerCaseFilter) ||
                   item.getDetails().toLowerCase().contains(lowerCaseFilter) ||
                   item.getCerificate().toLowerCase().contains(lowerCaseFilter);
        });
    });

    SortedList<model> sortedData = new SortedList<>(filteredData);
    sortedData.comparatorProperty().bind(control.table.comparatorProperty());
    control.table.setItems(sortedData);
}

public void addside() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/customerpopup/popupsc.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.pan.getScene().getWindow();
    }

  public void gstanddiscountload() {
    dao dao = new dao();
    model m = dao.getanddiscount();

    if (m != null) {
        control.gst.setText(String.valueOf(m.getGst()));
        control.discount.setText(String.valueOf(m.getDiscount()));
        
       
    }
    
}
   public void calculate(){
        try{
            double subtotal = parseDouble(control.subtotal.getText());
           double discount = parseDouble(control.discount.getText());
        double gst = parseDouble(control.gst.getText());

        double discountAmount = subtotal -(subtotal * discount/100);
        
        double total = discountAmount +(discountAmount * gst/100);
        
        control.grand_total.setText(String.format("%.2f",total ));
           

        }catch(NumberFormatException e){
            control.grand_total.setText("");
            
        }
            
        
        
        
}
   
   public void subtotalcalculate(){
       double subtotal = 0.0;
       for(model item : control.billtable.getItems())
       {
           subtotal += item.getPrice();
           
       }
       control.subtotal.setText(String.valueOf(subtotal));
       calculate();
       
       
   }
   
   public void popupbill()
   {
   
   StringBuilder receipt = new StringBuilder();
    receipt.append("====================== PR PIGEONS AND PETSHOP ======================\n\n");
    receipt.append("Customer:   ").append(control.cusname.getText()).append("\n");
    receipt.append("Phone:        ").append(control.cus_no.getText()).append("\n");
    receipt.append("Date:           ").append(control.date.getText()).append("\n");
    receipt.append("Time:           ").append(control.time.getText()).append("\n");
    receipt.append("Payment:     ").append(control.combo1.getValue()).append("\n");

     receipt.append("---------------------------------------------------------------------------------------------------------------------\n");
    receipt.append(String.format("%-40s %-25s %-25s %-10s %-10s\n","Category", "subCategory", "certificate","details","price"));
    receipt.append("----------------------------------------------------------------------------------------------------------------------\n");
    for (model item : control.billtable.getItems()) {
        receipt.append(
            fixLength(item.getName(), 40) + "" +
            fixLength(item.getScat_name(), 25) + "" +
            fixLength(item.getCerificate(), 25) + "" +
                    fixLength(item.getDetails(), 25) +""+ 
                    
            String.format("%10.2f\n", item.getPrice())
        );
    }
    receipt.append("----------------------------------------------------------------------------------------------------------------------\n");
    receipt.append("Subtotal:                                                                                                             ").append(control.subtotal.getText()).append("\n");
    receipt.append("Discount:                                                                                                            ").append(control.discount.getText()).append("\n");
    receipt.append("GST:                                                                                                                    ").append(control.gst.getText()).append("\n");
    receipt.append("----------------------------------------------------------------------------------------------------------------------\n\n");
    receipt.append("Grand Total:                                                                                                                  ").append(control.grand_total.getText()).append("\n\n");
    receipt.append("----------------------------------------------------------------------------------------------------------------------\n");
    
    receipt.append("                                                             Thank you! Visit Again   \n");

   Label receiptLabel = new Label(receipt.toString());
receiptLabel.setWrapText(true);

receiptLabel.setPrefHeight(600);

    Button printBtn = new Button("Print");
    printBtn.setOnAction(e -> printReceipt(receiptLabel));

    VBox box = new VBox(50, receiptLabel, printBtn);
    box.setAlignment(Pos.CENTER);
    Scene scene = new Scene(box, 1000, 600);

    Stage popup = new Stage();
    popup.setTitle("Receipt Preview");
    popup.setScene(scene);
    popup.show();
}
   private String fixLength(String text, int length) {
        if (length <= 3) { // safety
            return (text == null ? "" : text);
        }
        if (text == null) text = "";
        // if longer, cut and add "..."
        if (text.length() > length) {
            if (length > 3)
                text = text.substring(0, length - 3) + "...";
            else
                text = text.substring(0, length);
        }
        // pad to requested width (left-aligned)
        return String.format("%-" + length + "s", text);
    }
   public void printReceipt(Label receiptLabel) {
     
    PrinterJob job = PrinterJob.createPrinterJob();
    if (job != null && job.showPrintDialog(receiptLabel.getScene().getWindow())) {
        job.printPage(receiptLabel);
        job.endJob();
    }
}
   public void insert(){
       String customer = control.cusname.getText();
        String phone = control.cus_no.getText();
        
        String date = control.date.getText();
        int itemCount = control.billtable.getItems().size();
        double amount=Double.parseDouble(control.grand_total.getText());
        String paymethod = control.combo1.getValue();
String amountText = control.grand_total.getText(); 
if (amountText == null || amountText.isEmpty()) {
    amountText = "0"; // or show alert
}
double amount1 = Double.parseDouble(amountText);
       

        boolean inserted = d.insertSale(date, customer, itemCount, itemCount, phone, paymethod);
        if (inserted) {
            showAlert("Sale record inserted successfully!");
        } else {
            showAlert("Failed to insert sale!");
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

    

