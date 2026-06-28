package ParkingLot.Model;

import java.util.*;

import ParkingLot.Enum.VehicleType;

public class ParkingFloor {
  private int floorId;
  private Map<VehicleType, List<ParkingSpot>> parkingSpots;
  public Map<VehicleType, List<ParkingSpot>> getParkingSpots() {
    return parkingSpots;
  }
  public void setParkingSpots(Map<VehicleType, List<ParkingSpot>> parkingSpots) {
    this.parkingSpots = parkingSpots;
  }

  

}
