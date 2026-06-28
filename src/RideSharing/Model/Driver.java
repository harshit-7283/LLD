package RideSharing.Model;

public class Driver extends User{
   public boolean isAvailable;

  public boolean updateDriverStatus(boolean status){
    return this.isAvailable = status;
  }

  public boolean getDriverConfimation(){
    return true;
  }
}
