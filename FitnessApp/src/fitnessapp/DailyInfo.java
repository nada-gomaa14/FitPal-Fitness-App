
package fitnessapp;

import java.time.LocalDate;

public class DailyInfo {
    double sleep;
    double water;
    double calories;
    LocalDate date;
    
    //Constructor
    DailyInfo(LocalDate date, double water, double sleep, double calories){
        this.date = date;
        this.water = water;
        this.sleep = sleep;
        this.calories = calories;
    }
}        
