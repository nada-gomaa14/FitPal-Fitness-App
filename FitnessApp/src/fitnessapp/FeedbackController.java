
package fitnessapp;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

public class FeedbackController {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private RadioButton one;
    
    @FXML
    private RadioButton two;
    
    @FXML
    private RadioButton three;
    
    @FXML
    private RadioButton four;
    
    @FXML
    private RadioButton five;

    //Method that determines which option is selected and modifies the numbers accordingly, then moves to the "ThankYou.fxml" page
    @FXML
    public void rate(ActionEvent e) throws IOException{
        int rate = 0;
        if(one.isSelected()){
            rate = 1;
        }
        else if(two.isSelected()){
            rate = 2;
        }  
        else if(three.isSelected()){
            rate = 3;
        }  
        else if(four.isSelected()){
            rate = 4;
        }  
        else if(five.isSelected()){
            rate = 5;
        } 
        else {
            JOptionPane.showMessageDialog(null, "Please select a number from 1 to 5.");
        }
        
        switch(rate){
            case 1:
                Manage.one++;
                break;
            case 2:
                Manage.two++;
                break;
            case 3:
                Manage.three++;
                break;
            case 4:
                Manage.four++;
                break;
            case 5:
                Manage.five++;
        }
        
        Manage.num++;
                
        root = FXMLLoader.load(getClass().getResource("ThankYou.fxml"));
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

