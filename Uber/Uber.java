package Uber;

public class Uber {
    public Vehicle createRide(VehicleType vehicleType){
        return VehicleFactory.getVehicle(vehicleType);
    }
}
