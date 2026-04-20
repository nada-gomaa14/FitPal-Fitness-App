
package fitnessapp;

import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Admin extends FitnessApp implements Validation{
    String firstName;
    String lastName;
    private String email;
    String username;
    private String password;

    //Getters and setter for private fields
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

    //Constructor used when new admin
    Admin(String firstName, String lastName, String email){
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
    
    //Constructor used when loging in
    Admin(String username, String password){
        this.username = username;
        this.password = password;
    }
    
    //Overriding methods from interface "Validation"
    @Override
    public boolean emailValidation(String email){     
        if(email.matches("[a-z0-9]+@admin.com"))    //Email must end with "@admin.com"
            return true;
        else{
            JOptionPane.showMessageDialog(null, "INVALID EMAIL");
            return false;
        }
    }
    
    @Override
    public boolean usernameValidation(String username){
        if(username.matches("[a-z0-9]+_admin")){    //Username must end with "_admin"  
            return true; 
        }
        else{
            JOptionPane.showMessageDialog(null, "INVALID USERNAME");
            return false;
        }
    }
    
    @Override
    public boolean passwordValidation(String password){
        int digit=0;
        int lower=0;
        int upper=0;
        int special=0;
        if(password.length()<8)     //Password must be at least 8 characters long
            return false; 
        else{
            for(int i =0; i<password.length()-1; i++){
                char c=password.charAt(i);
                if(Character.isWhitespace(c))   //No whitespace allowed
                    return false;
                else if(Character.isDigit(c))   //At least 1 digit
                    digit++;
                else if(Character.isLowerCase(c))   //At least 1 lowercase
                    lower++;
                else if(Character.isUpperCase(c))   //At least 1 uppercase
                    upper++;
                else if(!Character.isWhitespace(c) && !Character.isLetterOrDigit(c))    //At least 1 special character
                    special++;
            }
        } 
        if(digit==0 || lower==0 || upper==0 || special==0){
            JOptionPane.showMessageDialog(null, "INVALID PASSWORD");
            return false;
        }
        else return true;
    }    
    
    //Method to login that validates admin credentials from the database
    public boolean login(String username, String password) throws SQLException{
        if(usernameValidation(username)==true && passwordValidation(password)==true){   
            resultSet = statement.executeQuery("SELECT username,password FROM admin WHERE username='"+username+"';");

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
                JOptionPane.showMessageDialog(null, "Make sure you are an admin!");
                return false;
            }          
        }  
        else return false;
    }    
    
    //Method that validates admin email from the database
    public boolean newAdmin(String fName, String lName, String mail) throws SQLException{
        if(emailValidation(mail)==true){   
            resultSet = statement.executeQuery("SELECT email FROM admin WHERE email ='"+mail+"';");
            
            if (resultSet.next()){
                if(resultSet.getString(1).equals(mail)){
                    return true;
                }
                else {
                    JOptionPane.showMessageDialog(null, "Are you sure this is your admin email? TRY AGAIN");
                    return false;
                }
            }
            else return false;
        }
        else return false;
    }    
}
