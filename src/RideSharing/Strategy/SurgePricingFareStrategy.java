package RideSharing.Strategy;

public class SurgePricingFareStrategy implements FareStrategy{
   private static int surge_amount = 30;
  public int calculateFare(int amount){
    return amount + 30;
  }
}
