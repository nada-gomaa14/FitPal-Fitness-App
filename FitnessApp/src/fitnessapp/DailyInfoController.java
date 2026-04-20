
package fitnessapp;

import java.io.*;
import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

public class DailyInfoController {
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private DatePicker date;
    
    @FXML
    private TextField water; 
    
    @FXML
    private TextField sleep; 
    
    @FXML
    private TextField calories;
    
    //Method that prints date, water, sleep and calories into a file
    public void insertFile(LocalDate d, double w, double s, double cal) throws FileNotFoundException{
        File file =  new File("C:/Users/Nada Gomaa/Desktop/dailyInfoReport.txt");
        PrintWriter write = new PrintWriter(file);
        write.println("Date: "+d);
        write.println("Water: "+w+"mL \t Sleep: "+s+"h \t Calories: "+cal+"Kcal");
        write.close();
    }
    
    //Method that reads date, water, sleep and calories, then calls the insertFile method
    @FXML
    public void save(ActionEvent e) throws FileNotFoundException{
        LocalDate d = date.getValue();
        double w = Double.parseDouble(water.getText());
        double s = Double.parseDouble(sleep.getText());
        double cal = Double.parseDouble(calories.getText());
        
        DailyInfo info = new DailyInfo(d, w, s,cal);
        insertFile(d, w, s, cal);
        JOptionPane.showMessageDialog(null, "SAVED SUCCESSFULLY");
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
