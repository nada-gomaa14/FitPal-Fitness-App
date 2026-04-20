
package fitnessapp;

public interface Validation {
    //Methods overriden in classes "Admin" and "User"
    public boolean emailValidation(String email);   
    public boolean usernameValidation(String username);
    public boolean passwordValidation(String password);
}
