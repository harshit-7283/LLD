package FoodOrdering.Model;

public class Order {
  int orderID;
  Customer customer;
  List<FoodItem> foodItems;
  String Address;
  double amount;
  OrderStatus orderStatus;
  PaymentStrategy PaymentStrategy;

  //once payment is done update order status;
}
