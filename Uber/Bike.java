package Uber;

public class Bike extends Vehicle{
    @Override
    public void rideStarted() {
        System.out.println("Bike ride is started");
    }

    @Override
    public void rideEnded() {
        System.out.println("Bike ride is ended");
    }
}
