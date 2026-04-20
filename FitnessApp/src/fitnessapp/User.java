
package fitnessapp;

import java.sql.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import javax.swing.JOptionPane;

public class User extends FitnessApp implements Validation{
    String firstName;
    String lastName;
    private char gender;
    private LocalDate dateOfBirth;
    private String email;
    String username;
    private String password;

    //Getters and setter for private fields
    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    //Constructor used when logging in
    User(String username, String password){
      this.username = username;
      this.password = password;
    }
    
    //Constructor used when signing up
    User(String firstName, String lastName, char gender, LocalDate dateOfBirth, String email, String username, String password){
        this.firstName = firstName;
        this.lastName = lastName; 
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.username = username;
        this.password = password;
    }
    
    //Method making sure the date is before current date
    public boolean dateValidation(LocalDate dateOfBirth){
        Date date = new Date();
        LocalDate currentDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        if(!dateOfBirth.isBefore(currentDate)){
            JOptionPane.showMessageDialog(null, "INVALID DATE OF BIRTH");
            return false;
        } 
        else return true;
    }

    //Overriding methods from interface "Validation"
    @Override
    public boolean emailValidation(String email){     
        if(email.matches("[a-z0-9]+@[a-z]+\\.[a-z]{2,3}"))      //Verifying email format
            return true;
        else{
            JOptionPane.showMessageDialog(null, "INVALID EMAIL");
            return false;
        }
    }
    
    @Override
    public boolean usernameValidation(String username){
        int number=0;
        int special=0;
        if(username.length()<8)     //Username must be at least 8 characters long
            return false;
        else{
            for(int i =0; i<username.length()-1; i++){
                char c=username.charAt(i);
                if(Character.isWhitespace(c))   //No white space
                    return false;
                else if(Character.isDigit(c))   //At least 1 digit
                    number++;
                else if(!Character.isWhitespace(c) && !Character.isLetterOrDigit(c))    //At least 1 special character
                    special++;
            }
        }
        if(number==0 || special==0){
            JOptionPane.showMessageDialog(null , "INVALID USERNAME");
            return false;
        }
        else return true;
    }
      
    @Override
    public boolean passwordValidation(String password){
        int digit=0;
        int lower=0;
        int upper=0;
        if(password.length()<8)     //Password must be at least 8 characters long 
            return false; 
        else{
            for(int i =0; i<password.length()-1; i++){
                char c=password.charAt(i);
                if(Character.isWhitespace(c))   //No white space
                    return false;
                else if(Character.isDigit(c))   //At least 1 digit
                    digit++;
                else if(Character.isLowerCase(c))   //At least 1 lower case
                    lower++;
                else if(Character.isUpperCase(c))   //At least 1 uppercase
                    upper++;
            }
        } 
        if(digit==0 || lower==0 || upper==0){
            JOptionPane.showMessageDialog(null, "INVALID PASSWORD");
            return false;
        }
        else return true;
    }    
    
    //Method to register that inserts user credentials into the database
    public boolean register(LocalDate dateOfBirth, String email, String username, String password) throws SQLException{
        if(dateValidation(dateOfBirth)==true && emailValidation(email)==true &&usernameValidation(username)==true && passwordValidation(password)==true){
            resultSet = statement.executeQuery("SELECT count(1) FROM user WHERE username='"+username+"';");
            
            if (resultSet.next()){
                statement.executeUpdate("INSERT INTO user (first_name, last_name, gender, date_of_birth, email, username, password) VALUES ('"+firstName+"', '"+lastName+"', '"+gender+"', '"+dateOfBirth+"', '"+email+"', '"+username+"', '"+password+"');");
                return true;
            }
            else{  
                JOptionPane.showMessageDialog(null,"USERNAME ALREADY EXISTS");
                return false;
            }    
        }
        else return false;   
    }
    
    //Method to login that validates user credentials from the database
    public boolean login(String username, String password) throws SQLException{
        if(usernameValidation(username)==true && passwordValidation(password)==true){
            resultSet = statement.executeQuery("SELECT username,password FROM user WHERE username='"+username+"';");
           
            if (resultSet.next()){
                if(resultSet.getString(1)==null){
                    JOptionPane.showMessageDialog(null, "INCORRECT USERNAME");
                    return false;
                }
                else if(!resultSet.getString(2).equals(password)){
                    JOptionPane.showMessageDialog(null, "INCORRECT PASSWORD");
                    return false;
                }
                else return true;
            }
            else {
                JOptionPane.showMessageDialog(null, "Make sure you have an account!");
                return false;
            }
        }
        else return false;
    } 
}
