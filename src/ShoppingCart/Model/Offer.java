package ShoppingCart.Model;

public abstract class Offer {
  String offerName;
  String desc;  
  public Offer(String offerName, String desc) {
    this.offerName = offerName;
    this.desc = desc;
  }

  public abstract void apply(Cart cart);

}
