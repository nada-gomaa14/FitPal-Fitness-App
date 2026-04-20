
package fitnessapp;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.stage.Stage;


public class AdminQController {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
 
    //Method to go to the "NewAdmin.fxml" page   
    @FXML
    public void yes(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("NewAdmin.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    //Method to go to the "AHome.fxml" page   
    @FXML
    public void no(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("AHome.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }   
}
