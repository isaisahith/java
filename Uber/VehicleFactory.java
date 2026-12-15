package Uber;

public class VehicleFactory {
    public static Vehicle getVehicle(VehicleType vehicleType){
        if(vehicleType == VehicleType.BIKE){
            return new Bike();
        } else if (vehicleType == VehicleType.CAR) {
            return new Car();
        }else{
            return null;
        }
    }
}
