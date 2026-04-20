
package fitnessapp;

import java.sql.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;

public class FitnessApp extends Application {
    static Connection connection;
    static Statement statement;
    ResultSet resultSet;

    @Override
    public void start(Stage stage) throws Exception {
        //The program begings with the page "Start.fxml"
        Parent root = FXMLLoader.load(getClass().getResource("Start.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException{        
        Class.forName("com.mysql.jdbc.Driver"); 
               
        //Establish  database connection
        connection = DriverManager.getConnection("jdbc:mysql://localhost/fitpal", "root", "root");
        
        statement = connection.createStatement();
                
        //Start the GUI
        launch(args);
    }
}    

