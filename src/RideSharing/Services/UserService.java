package RideSharing.Services;

import RideSharing.Enum.RideStatus;
import RideSharing.Model.Ride;
import RideSharing.Model.Rider;

public class UserService {
  
  public RideStatus showRideStatus(Rider rider, Ride ride){
    return rider.getRideStatus(ride);
  }
}
