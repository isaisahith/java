package Uber;

public class Car extends Vehicle{
    @Override
    public void rideStarted() {
        System.out.println("Car ride is started");
    }

    @Override
    void rideEnded() {
        System.out.println("Car ride is ended");
    }
}
