
package fitnessapp;

public class BMI {  
    static double weight;
    static double height;
    static double bmi;
    
    //Method to calculate the BMI using weight and height
    public static void calculateBMI(double weight, double height){
        BMI.weight = weight;
        BMI.height = height;
        BMI.bmi = (weight/(Math.pow(height, 2)))*10000;
    } 
}
