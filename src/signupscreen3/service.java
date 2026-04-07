/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package signupscreen3;

import java.io.IOException;
import java.sql.SQLException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

/**
 *
 * @author sivap
 */
public class service
{
    dao d = new dao();
    model data = new model();
    
    Sc3Controller control;
    

    service(Sc3Controller aThis)
    {
        this.control=aThis;
    }
    
    public void add() throws ClassNotFoundException, SQLException, IOException
    {
     int response=d.conntectjdbc(setinaccountcreate());
     Alert a1 = new Alert(Alert.AlertType.INFORMATION);
     if(response>0)
     {
         a1.setContentText("account create sucessfully");
         refreshFields();
     }
     a1.showAndWait();
     
     Stage st = new Stage();
     Parent root = FXMLLoader.load(getClass().getResource("/sc2/screen2.fxml"));
     Scene sc = new Scene(root);
     st.setScene(sc);
     st.show();
   
    control.panel3.getScene().getWindow().hide();
     
     
    }

    public model setinaccountcreate()
    {
       data.setName(control.txtuser.getText());
       data.setPassword(control.txtpws.getText());
        return data;
    }

    public void refreshFields() 
    {
       control.txtpws.setText(null);
       control.txtuser.setText(null);
       
}
}
