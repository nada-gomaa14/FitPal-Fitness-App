
package fitnessapp;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class StatisticsController implements Initializable {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private Label rating;
    
    //Method that modifies the label by invoking the statistics method in class "Manage"
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            rating.setText(Manage.statistics());
        }
        catch(ArithmeticException e){
            rating.setText("There are no \nfeedbacks yet.");
        }
    }    

    //Method to go back to the "AHome.fxml" page    
    @FXML
    public void switchToHome(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("AHome.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
