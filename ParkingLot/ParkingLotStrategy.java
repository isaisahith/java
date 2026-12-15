package ParkingLot;

public class ParkingLotStrategy {
    public static Strategy getStrategy(String day){
        if(day=="WE"){
            return new WeekendStrategy();
        }else{
            return new WeekDayStrategy();
        }
    }
}

// Builder
// Simple Factory
// Abstract Factory
// Adapter design factory
