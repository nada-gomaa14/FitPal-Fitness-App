
package fitnessapp;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javax.swing.JOptionPane;


public class BMIController extends UserController{

    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private TextField weight, height;
    
    //Method invoked when calculate BMI button is clicked, which reads the weight and height and calls the calculateBMI method, then prints a message accordingly    
    @FXML
    public void calculateBMI(ActionEvent e) throws IOException{
        double w = Double.parseDouble(weight.getText());
        double h = Double.parseDouble(height.getText());
        BMI.calculateBMI(w, h);
        
        if(BMI.bmi<18){
           JOptionPane.showMessageDialog(null, "It seems like your BMI is very low, this may indicate being underweight. Follow a suitable diet and exercise plan. ");
        }
        else if(BMI.bmi>=18 && BMI.bmi<=25){
          JOptionPane.showMessageDialog(null, "You have the perfect BMI! Follow our plans to help you maintain your progess.");
        }
        else{
          JOptionPane.showMessageDialog(null, "Your BMI is high. Follow our diet and exercise plan for a healthier lifestyle.");
        }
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
