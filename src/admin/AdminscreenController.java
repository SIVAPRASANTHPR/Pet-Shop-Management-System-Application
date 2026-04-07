

package admin;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;


public class AdminscreenController implements Initializable {
    @FXML
    public AnchorPane adpane;
    @FXML
    public Button back;
    @FXML
    public Button catbtn;
    @FXML
    public Button subbtn;

    service ser;
    @Override
    public void initialize(URL url, ResourceBundle rb)
    {
         ser = new service(this);
    }    

    @FXML
    private void back(ActionEvent event) throws IOException 
    {
        ser.back();
    }

    @FXML
    private void catbtn(ActionEvent event) throws IOException
    {
        ser.category();
    }

    @FXML
    private void subbtn(ActionEvent event) throws IOException 
    {
        ser.subcategory();
    }
    
}
