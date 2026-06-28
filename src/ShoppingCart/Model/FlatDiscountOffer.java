package ShoppingCart.Model;

public class FlatDiscountOffer extends Offer{
  private int discountAmount;

  public FlatDiscountOffer(String offerName, String desc, int discountAmount) {
    super(offerName, desc);
    this.discountAmount = discountAmount;
  }

  public void apply(Cart cart){
    
  }
}
