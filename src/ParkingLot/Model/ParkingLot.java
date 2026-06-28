package ParkingLot.Model;

import java.util.*;

import ParkingLot.Enum.VehicleType;

public class ParkingLot {
  private String name;
  String address;
  private List<ParkingFloor> parkingFloors;
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public String getAddress() {
    return address;
  }
  public void setAddress(String address) {
    this.address = address;
  }
  public List<ParkingFloor> getParkingFloors() {
    return parkingFloors;
  }
  public void setParkingFloors(List<ParkingFloor> parkingFloors) {
    this.parkingFloors = parkingFloors;
  }
  
}

