package ParkingLot;

public class WeekDayStrategy implements Strategy{
    @Override
    public int calculateBill(int hours) {
        return hours*20;
    }
}
