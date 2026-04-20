
package fitnessapp;

import java.io.IOException;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AdminController {
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private TextField username;
    
    @FXML
    private PasswordField password;
    
    Admin admin;
    
    //Method invoked when login button is clicked, which calls the admin constructor and login method, then moves to "AdminQ.fxml" page
    @FXML
    public void login(ActionEvent e) throws IOException, SQLException{
        String uname = username.getText();
        String pass = password.getText();
        
        admin = new Admin(uname, pass);
        boolean validity = admin.login(uname, pass);        
                
        if(validity){            
            root = FXMLLoader.load(getClass().getResource("AdminQ.fxml"));
            stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }      
    
    //Method to go back to the "Start.fxml" page
    @FXML
    public void back(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Start.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}