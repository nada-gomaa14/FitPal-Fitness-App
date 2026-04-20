
package fitnessapp;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.stage.Stage;

public class UHomeController {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;

    //Method to go to the "BMI.fxml" page
    @FXML
    public void switchToBMI(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("BMI.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }    

    //Method to go to the "DailyInfo.fxml" page    
    @FXML
    public void switchToDailyInfo(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("DailyInfo.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    //Method to go to the "Nutrition.fxml" page    
    @FXML
    public void switchToNutrition(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Nutrition.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    //Method to go to the "Exercise.fxml" page    
    @FXML
    public void switchToExercise(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Exercise.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    @FXML
    public void switchToFeedback(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Feedback.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    @FXML
    public void logOut(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Start.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
