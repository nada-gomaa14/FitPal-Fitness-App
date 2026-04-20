
package fitnessapp;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.stage.Stage;

public class ThankYouController {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
   
    //Method to go back to the "UHome.fxml" page    
    @FXML
    public void switchToHome(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("UHome.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
