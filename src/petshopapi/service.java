/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petshopapi;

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
    FXMLDocumentController control;

    service(FXMLDocumentController aThis)
    {
      this.control=aThis;  
    }
    
    public void login() throws IOException
    {
        Stage st = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/sc2/screen2.fxml"));
        Scene sc = new Scene(root);
        st.setScene(sc);
        st.show();
        control.panel1.getScene().getWindow().hide();
        
        
    }
    
    public void signup() throws IOException
    {
        Stage st = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/signupscreen3/sc3.fxml"));
        Scene sc = new Scene(root);
        st.setScene(sc);
        st.show();
        control.panel1.getScene().getWindow().hide();
        
    }
     public void admin() throws IOException
    {
        Stage st = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/admin/adminscreen.fxml"));
        Scene sc = new Scene(root);
        st.setScene(sc);
        st.show();
        control.panel1.getScene().getWindow().hide();
        
        
    }
    
}
