package RideSharing.Services;

import RideSharing.Enum.RideStatus;
import RideSharing.Model.Ride;
import RideSharing.Strategy.FareStrategy;

public class RideService {
  FareStrategy fareStrategy;
  
  public RideService(FareStrategy fareStrategy) {
    this.fareStrategy = fareStrategy;
  }

  public void startRide(Ride ride){
    ride.setRideStatus(RideStatus.TRANSIT);
  }

    public void completeRide(Ride ride){
    ride.setRideStatus(RideStatus.COMPLETED);
  }

  public int calculateFare(int amount){
    return fareStrategy.calculateFare(amount);
  }
}
