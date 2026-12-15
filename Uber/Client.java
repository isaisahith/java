package Uber;

import notifications.*;

public class Client {
    public static void main(String[] args){
        Uber uber = new Uber();

        Vehicle v = uber.createRide(VehicleType.BIKE);

        v.rideStarted();
        v.rideEnded();
        Vehicle v1 = uber.createRide(VehicleType.CAR);
        v1.rideStarted();
    }
}


