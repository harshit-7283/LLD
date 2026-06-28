package RideSharing.Model;

import RideSharing.Enum.RideStatus;
import RideSharing.Strategy.FareStrategy;

public class Ride {
  public  int rideId;
  private User rider;
  public Driver driver;
  private Location pickUp, drop;
  private double rideAmount;
  private RideStatus rideStatus;


  public RideStatus getRideStatus() {
    return rideStatus;
  }
  public void setRideStatus(RideStatus rideStatus) {
    this.rideStatus = rideStatus;
  }  
}
