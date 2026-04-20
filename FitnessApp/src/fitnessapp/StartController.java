
package fitnessapp;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.stage.Stage;

public class StartController {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    //Method to go to the "User.fxml" page    
    @FXML
    public void switchToUser(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("User.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    //Method to go to the "Admin.fxml" page
    @FXML
    public void switchToAdmin(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Admin.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();    
    }  
}
