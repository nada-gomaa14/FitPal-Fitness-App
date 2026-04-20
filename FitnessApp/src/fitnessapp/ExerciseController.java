
package fitnessapp;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;


public class ExerciseController implements Initializable{  
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private Label plan1, plan2, plan3;
    
    //Method that modifies the labels to print the different plans
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        String p1 = Exercise.plan1();
        String p2 = Exercise.plan2();
        String p3 = Exercise.plan3();

        plan1.setText(p1);
        plan2.setText(p2);
        plan3.setText(p3);
    }
    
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
