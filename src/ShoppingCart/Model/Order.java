package ShoppingCart.Model;

import java.util.List;

public class Order {
  private int orderId;
  private List<CartItem> cartItems;
  private User user;
  private int orderAmount;

  
  public Order(int orderId, List<CartItem> cartItems, User user, int orderAmount) {
    this.orderId = orderId;
    this.cartItems = cartItems;
    this.user = user;
    this.orderAmount = orderAmount;
  }
  public int getOrderId() {
    return orderId;
  }
  public void setOrderId(int orderId) {
    this.orderId = orderId;
  }
  public List<CartItem> getCartItems() {
    return cartItems;
  }
  public void setCartItems(List<CartItem> cartItems) {
    this.cartItems = cartItems;
  }
  public User getUser() {
    return user;
  }
  public void setUser(User user) {
    this.user = user;
  }
  public int getOrderAmount() {
    return orderAmount;
  }
  public void setOrderAmount(int orderAmount) {
    this.orderAmount = orderAmount;
  }

  
}
  
