
package fitnessapp;

import java.io.*;
import java.sql.*;

public class Manage extends FitnessApp{
    public static int one, two, three, four, five, num;
    
    //Method that returns a string  with the percentage of each rating
    public static String statistics() throws ArithmeticException{
        return "1 Star: "+(one/num*100)+"%\n2 Stars: "+(two/num*100)+"%\n3 Stars: "+(three/num*100)+"%\n4 Stars: "+(four/num*100)+"%\n5 Stars: "+(five/num*100)+"%";        
    }
    
    //Method that prints the user data from the database into a a file 
    public void printUserData() throws SQLException, ClassNotFoundException, FileNotFoundException{
        File file = new File("C:/Users/Nada Gomaa/Desktop/userInfo.txt");
        PrintWriter writer = new PrintWriter(file);
            
        resultSet = statement.executeQuery("SELECT first_name, last_name, gender, date_of_birth, email, username FROM user");
        
        while(resultSet.next()){
            writer.println("First name: "+resultSet.getString(1)+"   Last name: "+resultSet.getString(2)+"   Gender: "+resultSet.getString(3)+"   Date of birth: "+resultSet.getString(4)+"   Email: "+resultSet.getString(5)+"   Username: "+resultSet.getString(6));
        }
        writer.close();
    } 
}
