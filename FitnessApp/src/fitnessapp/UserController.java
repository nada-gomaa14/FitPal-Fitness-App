
package fitnessapp;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;


public class UserController {
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private TextField firstName, lastName, email, username, uname;
    
    @FXML
    private DatePicker dateOfBirth;
    
    @FXML
    private RadioButton M,F ;
    
    @FXML
    private PasswordField password, pass;
    
    User user;
    
    //Method invoked when login button is clicked, which calls the user constructor and login method, then moves to "UHome.fxml" page    
    @FXML
    public void login(ActionEvent e) throws IOException, SQLException{
        String uName = uname.getText();
        String passW = pass.getText();
        
        user = new User(uName, passW);
        boolean validity = user.login(uName, passW);        
                
        if(validity==true){
            root = FXMLLoader.load(getClass().getResource("UHome.fxml"));
            stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }
    
    //Method invoked when signup button is clicked, which calls the user constructor and register method, then moves to "UHome.fxml" page    
    @FXML
    public void signup(ActionEvent e) throws IOException, SQLException{
        String fname = firstName.getText();
        String lname = lastName.getText();
        char gender = getGender(e);
        LocalDate dob = dateOfBirth.getValue();
        String mail = email.getText();
        String uName = username.getText();
        String passW = password.getText();
        
        user = new User(fname, lname, gender, dob, mail, uName, passW);
        boolean validity = user.register(dob, mail, uName, passW);

        if(validity==true){
            root = FXMLLoader.load(getClass().getResource("UHome.fxml"));
            stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }    
    }  
    
    //Method that determines which gender was chosen
    @FXML
    public char getGender(ActionEvent e){
        if(M.isSelected()){
            return 'M';
        }
        else if(F.isSelected()){
            return 'F';
        }    
        else return 0;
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
