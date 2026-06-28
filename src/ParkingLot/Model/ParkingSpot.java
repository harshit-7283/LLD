package ParkingLot.Model;

import ParkingLot.Enum.VehicleType;

public class ParkingSpot {
  private int spotId;
  private int floorId;
  private VehicleType spotType;
  private boolean isEmpty;
  private Vehicle parkedVehicle;


  public boolean checkAvailablity(){
    return isEmpty = true;
    
  }

  public Vehicle getParkedVehicle(){
    return parkedVehicle;
  }

}
