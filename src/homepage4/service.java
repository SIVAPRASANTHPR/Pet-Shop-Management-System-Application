/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package homepage4;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service 
{
    Homesc4Controller control;

    service(Homesc4Controller aThis) 
    {
       this.control=aThis;
    }
    
   
   
    public void inventory() throws IOException
    {
        Stage st = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/inventory/inventorysc.fxml"));
        Scene sc = new Scene(root);
        st.setScene(sc);
        st.show();
        control.homepane.getScene().getWindow();
        
        
    }
    public void customers() throws IOException
    {
        Stage st = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/customerhistory/chsc.fxml"));
        Scene sc = new Scene(root);
        st.setScene(sc);
        st.show();
        control.homepane.getScene().getWindow();
        
        
    }
    public void saleshistory() throws IOException
    {
        Stage st = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/SALESHISTORY/saleshistorysc.fxml"));
        Scene sc = new Scene(root);
        st.setScene(sc);
        st.show();
        control.homepane.getScene().getWindow();
        
        
    }
    public void bill() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/billingscreen/billingsc.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.homepane.getScene().getWindow().hide();
    }
   public void settings() throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/setting/settingsc.fxml"));

            
            Stage stage = new Stage();
            stage.setTitle("Pets Page");
            stage.setScene(new Scene(root));
            stage.show();
            control.homepane.getScene().getWindow();
    }

    
        
    }

    

