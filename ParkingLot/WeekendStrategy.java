package ParkingLot;

public class WeekendStrategy implements Strategy{

    @Override
    public int calculateBill(int hours) {
        return hours*50;
    }
}
