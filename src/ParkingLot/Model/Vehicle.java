package ParkingLot.Model;

import ParkingLot.Enum.VehicleType;

public class Vehicle {
  private String vehicleNo;
  private VehicleType vehType;

  public Vehicle( String vehicleNo, VehicleType vehType) {
    this.vehicleNo = vehicleNo;
    this.vehType = vehType;
  }
  
}
