package ParkingLot.Services;

import java.util.List;
import java.util.Map;

import ParkingLot.Enum.VehicleType;
import ParkingLot.Model.ParkingFloor;
import ParkingLot.Model.ParkingLot;
import ParkingLot.Model.ParkingSpot;
import ParkingLot.Model.ParkingTicket;

public class ParkingLotService {
  private ParkingLot  parkingLot;

  public ParkingLotService(ParkingLot parkingLot) {
    this.parkingLot = parkingLot;
  }
  
  public ParkingSpot getAvailableSpot(VehicleType type){
    List<ParkingFloor> floors = parkingLot.getParkingFloors();
    for(ParkingFloor floor : floors){
      Map<VehicleType, List<ParkingSpot>> spot = floor.getParkingSpots();
      for(ParkingSpot parkingSpot : spot.get(type)){
          if(parkingSpot.checkAvailablity() == true) return parkingSpot;
      }
    }
    return null;
  }

  public ParkingTicket generateTIcket(ParkingSpot parkingSpot){
    return new ParkingTicket();
  }

    public boolean parkVehicle(ParkingTicket parkingTicket){
    return true;
  }

}
