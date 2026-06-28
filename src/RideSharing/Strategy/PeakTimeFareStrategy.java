package RideSharing.Strategy;

public class PeakTimeFareStrategy implements FareStrategy{
  private static int peak_amount = 20;
  public int calculateFare(int amount){
    return amount + peak_amount;
  }
}
