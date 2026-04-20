
package fitnessapp;

import java.io.IOException;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class NewAdminController extends AdminController{
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private TextField firstName, lastName, email;
    
    //Method invoked when save button is clicked, which calls the admin constructor and newAdmin method, then moves to "AHome.fxml" page
    @FXML
    public void save(ActionEvent e) throws IOException, SQLException {
        String fName = firstName.getText();
        String lName = lastName.getText();
        String mail = email.getText();

        admin = new Admin(fName, lName, mail);
        boolean validity = admin.newAdmin(fName,lName, mail);
                
        if(validity){
            root = FXMLLoader.load(getClass().getResource("AHome.fxml"));
            stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }

    //Method to go back to the "AdminQ.fxml" page    
    @FXML
    @Override
    public void back(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("AdminQ.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
