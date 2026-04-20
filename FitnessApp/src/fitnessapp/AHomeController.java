
package fitnessapp;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

public class AHomeController {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    Manage manage = new Manage();

    //Method to go the "Statistics.fxml" page
    @FXML
    public void statistics(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Statistics.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    //Method that invokes the printUserData method in class "Manage"
    @FXML
    public void downloadUserData(ActionEvent e) {
        try {
            manage.printUserData();
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "SQL EXCEPTION");
        }
        catch (FileNotFoundException exc) {
            JOptionPane.showMessageDialog(null, "FILE NOT FOUND");
        }
        catch (ClassNotFoundException excep){
            JOptionPane.showMessageDialog(null, "CLASS NOT FOUND");
        }
        JOptionPane.showMessageDialog(null, "DOWNLOADED SUCCESSFULLY");
    }
    
    //Method to return to the "Start.fxml" page
    @FXML
    public void logOut(ActionEvent e) throws IOException{
        root = FXMLLoader.load(getClass().getResource("Start.fxml"));
        stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
