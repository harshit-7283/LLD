package RideSharing.Model;

import java.util.ArrayList;
import java.util.List;

import RideSharing.Enum.RideStatus;

public class Rider extends User {
  private List<Ride> rides = new ArrayList<>();
  
  public RideStatus getRideStatus(Ride ride){
    return ride.getRideStatus();
  }
}
