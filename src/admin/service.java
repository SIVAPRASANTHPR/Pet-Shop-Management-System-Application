/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package admin;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service {
   AdminscreenController control;
    service(AdminscreenController aThis) {
        this.control=aThis;
    }
    
   public void category() throws IOException
   {
       Parent root = FXMLLoader.load(getClass().getResource("/Category/category.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.adpane.getScene().getWindow().hide();
     
   }
   public void subcategory() throws IOException
   {
       Parent root = FXMLLoader.load(getClass().getResource("/subcategory/subcategory.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.adpane.getScene().getWindow().hide();
     
   }
   public void back() throws IOException
   {
       Parent root = FXMLLoader.load(getClass().getResource("/petshopapi/FXMLDocument.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.adpane.getScene().getWindow().hide();
     
   }
}
