/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sc2;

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
    dao DAO = new dao();
    model udata = new model();
    
    Screen2Controller control;

    service(Screen2Controller aThis) 
    {
        this.control = aThis;
    }
    
    public void checkuser() throws ClassNotFoundException, SQLException, IOException
    {
     udata.setName(control.usernametxt.getText());
     udata.setPassword(control.userpasstxt.getText());
     
     model result = DAO.jdbcconnect(udata);
     if(control.usernametxt.getText().equals(result.getName())&& control.userpasstxt.getText().equals(result.getPassword()))
     {
         Stage st = new Stage();
         Parent root =FXMLLoader.load(getClass().getResource("/homepage4/homesc4.fxml"));
         Scene sc = new Scene(root);
         st.setScene(sc);
         st.show();
         control.panel2.getScene().getWindow().hide();
         
     }
     else
     {
         Alert a1 = new Alert(Alert.AlertType.INFORMATION);
        a1.setContentText(" NO USER FOUND");
        a1.showAndWait();
         
         
         
     }
    }
}
