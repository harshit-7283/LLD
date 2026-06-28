package RideSharing.Services;

import java.util.*;

import RideSharing.Enum.RideStatus;
import RideSharing.Model.Driver;
import RideSharing.Model.Location;
import RideSharing.Model.Ride;

public class DriverService {
  List<Driver> drivers = new ArrayList<>();

  public void addDriver(Driver driver){
    drivers.add(driver);
  }

  public Driver getNearByDriver(Location location){
    Driver nearDriver = null;
    for(Driver driver : drivers){

      //write logic
      nearDriver = driver;
    }
    return nearDriver;
  }

  public boolean acceptRide(Ride ride, Driver driver){
    ride.setRideStatus(RideStatus.CONFIRMED);
    driver.isAvailable = false;
    ride.driver = driver;
    return true;

  }
}
