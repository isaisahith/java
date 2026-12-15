package ParkingLot;

public class ParkingLot {
    public void calculateBill(int hours){
        String day = "WD";

        Strategy strategy = ParkingLotStrategy.getStrategy(day);
        int bill = strategy.calculateBill(hours);
        System.out.println("Your bill is : "+bill);
    }
}
